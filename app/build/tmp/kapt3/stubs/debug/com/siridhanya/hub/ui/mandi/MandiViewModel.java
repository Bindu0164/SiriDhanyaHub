package com.siridhanya.hub.ui.mandi;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u0018R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010\u00a8\u0006\u0019"}, d2 = {"Lcom/siridhanya/hub/ui/mandi/MandiViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_prices", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/siridhanya/hub/data/model/MandiPrice;", "_selectedFilter", "", "allPrices", "milletFilters", "getMilletFilters", "()Ljava/util/List;", "prices", "Landroidx/lifecycle/LiveData;", "getPrices", "()Landroidx/lifecycle/LiveData;", "selectedFilter", "getSelectedFilter", "filterByMillet", "", "milletName", "getPriceById", "id", "", "app_debug"})
public final class MandiViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.siridhanya.hub.data.model.MandiPrice> allPrices = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<com.siridhanya.hub.data.model.MandiPrice>> _prices = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.siridhanya.hub.data.model.MandiPrice>> prices = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.String> _selectedFilter = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.String> selectedFilter = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> milletFilters = null;
    
    public MandiViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.siridhanya.hub.data.model.MandiPrice>> getPrices() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.String> getSelectedFilter() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getMilletFilters() {
        return null;
    }
    
    public final void filterByMillet(@org.jetbrains.annotations.NotNull()
    java.lang.String milletName) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.siridhanya.hub.data.model.MandiPrice getPriceById(int id) {
        return null;
    }
}