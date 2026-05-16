package com.siridhanya.hub.data.model;

/**
 * Represents a millet price entry at a specific mandi (market)
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0011J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0005H\u00c6\u0003J\t\u0010*\u001a\u00020\u0005H\u00c6\u0003J\t\u0010+\u001a\u00020\u0005H\u00c6\u0003J\t\u0010,\u001a\u00020\u0005H\u00c6\u0003J\t\u0010-\u001a\u00020\u0005H\u00c6\u0003J\t\u0010.\u001a\u00020\tH\u00c6\u0003J\t\u0010/\u001a\u00020\tH\u00c6\u0003J\t\u00100\u001a\u00020\tH\u00c6\u0003J\t\u00101\u001a\u00020\tH\u00c6\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u00c6\u0003J}\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005H\u00c6\u0001J\u0013\u00104\u001a\u00020\u00192\b\u00105\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00106\u001a\u00020\u0003H\u00d6\u0001J\t\u00107\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0012\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\n\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010!\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014R\u0011\u0010\f\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0014R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\'\u00a8\u00068"}, d2 = {"Lcom/siridhanya/hub/data/model/MandiPrice;", "", "id", "", "milletName", "", "milletNameKannada", "mandiName", "currentPrice", "", "previousPrice", "weeklyHigh", "weeklyLow", "weeklyPrices", "", "lastUpdated", "unit", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDDLjava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "changePercent", "getChangePercent", "()D", "getCurrentPrice", "getId", "()I", "isUp", "", "()Z", "getLastUpdated", "()Ljava/lang/String;", "getMandiName", "getMilletName", "getMilletNameKannada", "getPreviousPrice", "priceChange", "getPriceChange", "getUnit", "getWeeklyHigh", "getWeeklyLow", "getWeeklyPrices", "()Ljava/util/List;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
public final class MandiPrice {
    private final int id = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String milletName = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String milletNameKannada = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String mandiName = null;
    private final double currentPrice = 0.0;
    private final double previousPrice = 0.0;
    private final double weeklyHigh = 0.0;
    private final double weeklyLow = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.Double> weeklyPrices = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String lastUpdated = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String unit = null;
    
    public MandiPrice(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String milletName, @org.jetbrains.annotations.NotNull()
    java.lang.String milletNameKannada, @org.jetbrains.annotations.NotNull()
    java.lang.String mandiName, double currentPrice, double previousPrice, double weeklyHigh, double weeklyLow, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Double> weeklyPrices, @org.jetbrains.annotations.NotNull()
    java.lang.String lastUpdated, @org.jetbrains.annotations.NotNull()
    java.lang.String unit) {
        super();
    }
    
    public final int getId() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getMilletName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getMilletNameKannada() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getMandiName() {
        return null;
    }
    
    public final double getCurrentPrice() {
        return 0.0;
    }
    
    public final double getPreviousPrice() {
        return 0.0;
    }
    
    public final double getWeeklyHigh() {
        return 0.0;
    }
    
    public final double getWeeklyLow() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Double> getWeeklyPrices() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLastUpdated() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getUnit() {
        return null;
    }
    
    public final double getPriceChange() {
        return 0.0;
    }
    
    public final boolean isUp() {
        return false;
    }
    
    public final double getChangePercent() {
        return 0.0;
    }
    
    public final int component1() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    public final double component5() {
        return 0.0;
    }
    
    public final double component6() {
        return 0.0;
    }
    
    public final double component7() {
        return 0.0;
    }
    
    public final double component8() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Double> component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.siridhanya.hub.data.model.MandiPrice copy(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String milletName, @org.jetbrains.annotations.NotNull()
    java.lang.String milletNameKannada, @org.jetbrains.annotations.NotNull()
    java.lang.String mandiName, double currentPrice, double previousPrice, double weeklyHigh, double weeklyLow, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Double> weeklyPrices, @org.jetbrains.annotations.NotNull()
    java.lang.String lastUpdated, @org.jetbrains.annotations.NotNull()
    java.lang.String unit) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}