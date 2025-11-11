class VoiceRecognition {
    constructor() {
        this.recognition = null;
        this.isListening = false;
        this.concierge = concierge;
        
        this.initializeVoiceRecognition();
    }

    initializeVoiceRecognition() {
        if ('webkitSpeechRecognition' in window) {
            this.recognition = new webkitSpeechRecognition();
            this.recognition.continuous = false;
            this.recognition.interimResults = false;
            this.recognition.lang = 'en-US';

            this.recognition.onstart = () => {
                this.isListening = true;
                this.updateUI(true);
            };

            this.recognition.onresult = (event) => {
                const transcript = event.results[0][0].transcript;
                this.processVoiceCommand(transcript);
            };

            this.recognition.onerror = (event) => {
                console.error('Speech recognition error:', event.error);
                this.isListening = false;
                this.updateUI(false);
                
                if (event.error === 'not-allowed') {
                    concierge.addMessageToChat('concierge', 
                        'Microphone access denied. Please allow microphone permissions to use voice control.');
                }
            };

            this.recognition.onend = () => {
                this.isListening = false;
                this.updateUI(false);
            };
        } else {
            console.warn('Speech recognition not supported in this browser');
            concierge.addMessageToChat('concierge', 
                'Voice recognition is not supported in your browser. Please use Chrome or Edge for voice control.');
        }
    }

    processVoiceCommand(transcript) {
        // Add user voice message to chat
        concierge.addMessageToChat('user', transcript);
        
        // Process through AI concierge
        fetch('/api/concierge/voice-command', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({
                audioData: '', // In real app, this would be audio data
                roomId: concierge.currentRoom,
                guestId: concierge.currentGuest,
                transcribedText: transcript
            })
        })
        .then(response => response.json())
        .then(data => {
            if (data.success) {
                concierge.addMessageToChat('concierge', data.response);
                
                // Update room status if it was a control command
                if (concierge.isRoomControlCommand(transcript)) {
                    concierge.updateRoomStatus();
                }
            } else {
                concierge.addMessageToChat('concierge', 
                    'Sorry, I had trouble processing your voice command. Please try again.');
            }
        })
        .catch(error => {
            console.error('Voice command error:', error);
            concierge.addMessageToChat('concierge', 
                'Voice command service unavailable. Please try typing your request.');
        });
    }

    startListening() {
        if (this.recognition && !this.isListening) {
            this.recognition.start();
        }
    }

    stopListening() {
        if (this.recognition && this.isListening) {
            this.recognition.stop();
        }
    }

    toggleListening() {
        if (this.isListening) {
            this.stopListening();
        } else {
            this.startListening();
        }
    }

    updateUI(listening) {
        const voiceButton = document.getElementById('voiceButton');
        const voiceStatus = document.getElementById('voiceStatus');
        
        if (listening) {
            voiceButton.innerHTML = '<i class="fas fa-microphone-slash me-2"></i> Stop Listening';
            voiceButton.className = 'btn btn-danger btn-sm';
            voiceStatus.classList.remove('d-none');
            document.body.classList.add('listening');
        } else {
            voiceButton.innerHTML = '<i class="fas fa-microphone me-2"></i> Voice Control';
            voiceButton.className = 'btn btn-light btn-sm';
            voiceStatus.classList.add('d-none');
            document.body.classList.remove('listening');
        }
    }
}

// Global voice recognition instance
const voiceRecognition = new VoiceRecognition();

// Global function for HTML onclick
function toggleVoiceControl() {
    voiceRecognition.toggleListening();
}