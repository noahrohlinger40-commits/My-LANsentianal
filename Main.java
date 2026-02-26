/*
Project Name: LanSentinel
Local Network Device Dashboard
Author: Noah R.

Description: LanSentinel is a Java-based application designed to monitor and manage devices on a local network. It provides a user-friendly dashboard that displays connected devices, their IP addresses, and their status (online/offline). The application uses Java's networking capabilities to check the reachability of devices and can be extended to include additional features such as device categorization, alerts for new devices, and historical data tracking.

*/

import java.io.IOException;
import java.net.InetAddress;

public class Main {
    /**
     * @param args
     */
    public static void main(String[] args) {
    String subnet = ""; // replace with the IP address you want to check
int timeout = 1000; // timeout in milliseconds
int onlineCount = 0; // counter for online devices

System.out.println("Scanning IP: " + subnet);

for (int i = 1; i <= 10; i++) { // adjust the range as needed
    String ip = subnet + i; // construct the IP address to check
    

try {
    InetAddress inet = InetAddress.getByName(ip);
    
    long start = System.currentTimeMillis();
    boolean reachable = inet.isReachable(timeout);
    long end = System.currentTimeMillis();
    
    if (reachable) {
        
        onlineCount++; // increment the online device count

        System.out.println("Online | IP: " + ip + " | Hostname: " + inet.getHostName() + " | Time: " + (end - start) + " ms");

    }
} catch (IOException e) {
    System.out.println("Error: " + e.getMessage());
      }
    }
    System.out.println("\nScan complete.");

    System.out.println("Total online devices: " + onlineCount); // print the total count of online devices
  }
}