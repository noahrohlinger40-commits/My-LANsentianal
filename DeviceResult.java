public class DeviceResult {
    private final String ip;
    private final String hostname;
    private final boolean reachable;
    private final long responseTimeMs;

    public DeviceResult(String ip, String hostname, boolean reachable, long responseTimeMs) {
        this.ip = ip;
        this.hostname = hostname;
        this.reachable = reachable;
        this.responseTimeMs = responseTimeMs;
    }
    public String getIp() {
        return ip;
    }
    public String getHostname() {
        return hostname;
    }
    public boolean isReachable() {
        return reachable;
    }
    public long getResponseTimeMs() {
        return responseTimeMs;
    }
    @Override
    public String toString() {
        String status = reachable ? "Online" : "Offline";
        String host = (hostname == null || hostname.isBlank()) ? "Unknown Hostname" : hostname;
        return String.format("DeviceResult{ip='%s', hostname='%s', status=%s, responseTimeMs=%d}", ip, host, status, responseTimeMs);
    }
}
