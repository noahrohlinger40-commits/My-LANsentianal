/*
Project Name: LanSentinel
Local Network Device Dashboard
Author: Noah R.

Description: LanSentinel is a Java-based application designed to monitor and manage devices on a local network. It provides a user-friendly dashboard that displays connected devices, their IP addresses, and their status (online/offline). The application uses Java's networking capabilities to check the reachability of devices and can be extended to include additional features such as device categorization, alerts for new devices, and historical data tracking.

*/

import java.net.InetAddress;

public class Main {
    public static void main(String[] args) {
    String ip = ""; // replace with the IP address you want to check
int timeout = 1000; // timeout in milliseconds

try {
    InetAddress inet = InetAddress.getByName(ip);
    
    long start = System.currentTimeMillis();
    boolean reachable = inet.isReachable(timeout);
    long end = System.currentTimeMillis();
    
    if (reachable) {
        System.out.println("Host " + ip + " is reachable.");
        System.out.println("Time taken: " + (end - start) + " ms");
    } else {
        System.out.println("Host " + ip + " is not reachable.");
        System.out.println("Time taken: " + (end - start) + " ms");
    }
} catch (Exception e) {
    System.out.println("Error: " + e.getMessage());
    e.printStackTrace();
        }
    }
}