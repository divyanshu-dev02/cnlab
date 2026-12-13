# Computer Networks Lab Programs

## Read the code on mobile

Open an image below, then zoom in to read the source. Each image contains a complete program:

- [CRC](images/Crc.png)
- [Sliding Window](images/SlidingWindowProtocol.png)
- [Shortest Path Algorithms](images/ShortestPathAlgorithms.png)
- [RSA](images/RSA.png)
- [UDP Client](images/UDPClient.png)
- [UDP Server](images/UDPServer.png)
- [TCP Client](images/TCPClient.png)
- [TCP Server](images/TCPServer.png)
- [Leaky Bucket](images/LeakyBucketQueue.png)

## View source from GitHub

These commands work in terminals where `curl` is installed and the computer is online. On Linux, macOS, Git Bash, and Command Prompt, use `curl`. In Windows PowerShell, replace `curl` with `curl.exe` so PowerShell does not run its `curl` alias instead. Without `-o` or `-O`, the source is printed in the terminal.

```sh
curl -fsSL https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/Crc.java
curl -fsSL https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/SlidingWindowProtocol.java
curl -fsSL https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/ShortestPathAlgorithms.java
curl -fsSL https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/RSA.java
curl -fsSL https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/UDPClient.java
curl -fsSL https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/UDPServer.java
curl -fsSL https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/TCPClient.java
curl -fsSL https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/TCPServer.java
curl -fsSL https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/LeakyBucketQueue.java
```

For example, to save a file instead of just displaying it, add `-o Crc.java` before the URL.

## Use the programs offline

`curl` cannot fetch files from GitHub when the computer has no internet connection. While online, download the repository as a ZIP using GitHub's **Code > Download ZIP**, or clone the repository. Keep the extracted folder on the computer or copy it to a USB drive. Later, open a terminal in that folder and view the local files without internet:

```sh
cat Crc.java
```

In Windows PowerShell, use `Get-Content .\Crc.java`; in Command Prompt, use `type Crc.java`. You can compile and run a local program without internet if a Java JDK is installed (`javac Crc.java`, then `java Crc`). Install the JDK before going offline if it is not already available.

## Run the TCP file transfer

The server listens only on this computer and sends files placed directly inside the `shared` folder. This repository includes `shared/sample.txt` for a test. From the repository folder, open one terminal and start the server:

```sh
javac TCPServer.java TCPClient.java
java TCPServer
```

In a second terminal, run the client and enter `sample.txt` when prompted:

```sh
java TCPClient
```

The server handles one client, then exits. Restart it before another request. Keep the two terminals in the same repository folder so the server can find `shared/sample.txt`.

Programs included: CRC, sliding window, Bellman-Ford and path-vector routing, RSA, UDP and TCP client/server examples, and Leaky Bucket.