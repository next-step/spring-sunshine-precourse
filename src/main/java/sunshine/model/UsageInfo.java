package sunshine.model;

public class UsageInfo {
    private int inputTokens;
    private int outputTokens;
    private int totalTokens;
    private String modelName;
    private boolean cacheUsed;
    private double estimatedCost;

    public UsageInfo(int inputTokens, int outputTokens, String modelName, boolean cacheUsed, double estimatedCost) {
        this.inputTokens = inputTokens;
        this.outputTokens = outputTokens;
        this.totalTokens = inputTokens + outputTokens;
        this.modelName = modelName;
        this.cacheUsed = cacheUsed;
        this.estimatedCost = estimatedCost;
    }

    // Getters
    public int getInputTokens() { return inputTokens; }
    public int getOutputTokens() { return outputTokens; }
    public int getTotalTokens() { return totalTokens; }
    public String getModelName() { return modelName; }
    public boolean isCacheUsed() { return cacheUsed; }
    public double getEstimatedCost() { return estimatedCost; }
}