# Computer Networks Lab Programs

To print a program's source directly in your Ubuntu terminal, run `curl` with its raw GitHub URL. Do not add `-O`, which saves the output as a file:

```bash
curl https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/Crc.java
curl https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/SlidingWindowProtocol.java
curl https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/ShortestPathAlgorithms.java
curl https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/RSA.java
curl https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/UDPClient.java
curl https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/UDPServer.java
curl https://raw.githubusercontent.com/divyanshu-dev02/cnlab/main/LeakyBucketQueue.java
```

Compile a downloaded program with `javac FileName.java` and run it with `java ClassName` (replace the names with the program's actual filename and class name).

Programs included: CRC, sliding window, Bellman-Ford and path-vector routing, RSA, UDP client/server, and Leaky Bucket.