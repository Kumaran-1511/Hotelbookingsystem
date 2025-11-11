class AIConcierge {
    constructor() {
        this.currentRoom = '101';
        this.currentGuest = 'demo-guest-' + Date.now();
        this.isVoiceActive = false;
    }

    async sendMessage(message) {
        const chatMessages = document.getElementById('chatMessages');
        
        // Add user message
        this.addMessageToChat('user', message);
        
        // Clear input
        document.getElementById('chatInput').value = '';
        
        try {
            const response = await fetch('/api/concierge/chat', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    message: message,
                    roomId: this.currentRoom,
                    guestId: this.currentGuest
                })
            });
            
            const data = await response.json();
            this.addMessageToChat('concierge', data.response);
            
            // Update room status after certain commands
            if (this.isRoomControlCommand(message)) {
                this.updateRoomStatus();
            }
            
        } catch (error) {
            this.addMessageToChat('concierge', 'Sorry, I encountered an error. Please try again.');
            console.error('Chat error:', error);
        }
    }

    addMessageToChat(sender, message) {
        const chatMessages = document.getElementById('chatMessages');
        const messageDiv = document.createElement('div');
        
        messageDiv.className = sender === 'user' ? 'user-message' : 'concierge-message';
        messageDiv.innerHTML = `
            <div class="message-avatar">
                <i class="fas ${sender === 'user' ? 'fa-user' : 'fa-robot'}"></i>
            </div>
            <div class="message-content">
                <strong>${sender === 'user' ? 'You' : 'AI Concierge'}:</strong> ${message}
            </div>
        `;
        
        chatMessages.appendChild(messageDiv);
        chatMessages.scrollTop = chatMessages.scrollHeight;
    }

    async updateRoomStatus() {
        try {
            const response = await fetch(`/api/concierge/room-status/${this.currentRoom}`);
            const data = await response.json();
            
            if (data.success) {
                const room = data.room;
                document.getElementById('currentTemp').textContent = room.temperature + '°C';
                document.getElementById('currentLighting').textContent = room.lightingLevel + '%';
                document.getElementById('currentCurtains').textContent = room.curtainsOpen ? 'Open' : 'Closed';
            }
        } catch (error) {
            console.error('Failed to update room status:', error);
        }
    }

    isRoomControlCommand(message) {
        const lowerMessage = message.toLowerCase();
        return lowerMessage.includes('temperature') || 
               lowerMessage.includes('light') || 
               lowerMessage.includes('curtain') ||
               lowerMessage.includes('music');
    }
}

// Global concierge instance
const concierge = new AIConcierge();

// Global functions for HTML onclick
function sendMessage() {
    const input = document.getElementById('chatInput');
    const message = input.value.trim();
    
    if (message) {
        concierge.sendMessage(message);
    }
}

function handleKeyPress(event) {
    if (event.key === 'Enter') {
        sendMessage();
    }
}

function quickAction(action) {
    const actions = {
        'temperature': "Adjust the room temperature to 22 degrees",
        'lighting': "Set the lights to reading mode",
        'service': "Show me the room service menu",
        'housekeeping': "I need extra towels delivered to my room"
    };
    
    document.getElementById('chatInput').value = actions[action];
    sendMessage();
}