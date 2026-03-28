import socket

# Set up the server socket
server_socket = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
server_socket.bind(("localhost", 12345))

print("UDP server up and listening")

# Continuously listen for incoming messages
while True:
    # Receive message from a client
    message, client_address = server_socket.recvfrom(1024)
    print(f"Received message from {client_address}: {message.decode()}")

    # Send a response back to the client
    response = "Message received"
    server_socket.sendto(response.encode(), client_address)
