package com.siridhanya.hub.data.repository;

/**
 * Central data repository providing simulated live data for millets,
 * mandi prices, recipes, and FPO contacts.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004\u00a8\u0006\f"}, d2 = {"Lcom/siridhanya/hub/data/repository/DataRepository;", "", "()V", "getFpoContacts", "", "Lcom/siridhanya/hub/data/model/FpoContact;", "getMandiPrices", "Lcom/siridhanya/hub/data/model/MandiPrice;", "getMillets", "Lcom/siridhanya/hub/data/model/Millet;", "getRecipes", "Lcom/siridhanya/hub/data/model/Recipe;", "app_debug"})
public final class DataRepository {
    @org.jetbrains.annotations.NotNull()
    public static final com.siridhanya.hub.data.repository.DataRepository INSTANCE = null;
    
    private DataRepository() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.siridhanya.hub.data.model.Millet> getMillets() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.siridhanya.hub.data.model.MandiPrice> getMandiPrices() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.siridhanya.hub.data.model.Recipe> getRecipes() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.siridhanya.hub.data.model.FpoContact> getFpoContacts() {
        return null;
    }
}