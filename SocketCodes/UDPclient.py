import socket

# Set up the client socket
client_socket = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)

# Server address and port
server_address = ("localhost", 12345)

# Message to send
message = "Hello, UDP server!"
client_socket.sendto(message.encode(), server_address)

# Receive a response from the server
response, server = client_socket.recvfrom(1024)
print(f"Server response: {response.decode()}")

# Close the client socket
client_socket.close()
