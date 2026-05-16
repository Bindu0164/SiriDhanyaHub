package com.siridhanya.hub.ui.recipe.adapter;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0015\u0016B-\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\bJ\u001c\u0010\f\u001a\u00020\u00062\n\u0010\r\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u001c\u0010\u000f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0014\u0010\u0013\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\nR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/siridhanya/hub/ui/recipe/adapter/RecipeAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/siridhanya/hub/data/model/Recipe;", "Lcom/siridhanya/hub/ui/recipe/adapter/RecipeAdapter$ViewHolder;", "onRecipeClick", "Lkotlin/Function1;", "", "onSaveClick", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "savedIds", "", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateSavedIds", "ids", "DiffCallback", "ViewHolder", "app_debug"})
public final class RecipeAdapter extends androidx.recyclerview.widget.ListAdapter<com.siridhanya.hub.data.model.Recipe, com.siridhanya.hub.ui.recipe.adapter.RecipeAdapter.ViewHolder> {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.siridhanya.hub.data.model.Recipe, kotlin.Unit> onRecipeClick = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.siridhanya.hub.data.model.Recipe, kotlin.Unit> onSaveClick = null;
    @org.jetbrains.annotations.NotNull()
    private java.util.Set<java.lang.Integer> savedIds;
    
    public RecipeAdapter(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.siridhanya.hub.data.model.Recipe, kotlin.Unit> onRecipeClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.siridhanya.hub.data.model.Recipe, kotlin.Unit> onSaveClick) {
        super(null);
    }
    
    public final void updateSavedIds(@org.jetbrains.annotations.NotNull()
    java.util.Set<java.lang.Integer> ids) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.siridhanya.hub.ui.recipe.adapter.RecipeAdapter.ViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.siridhanya.hub.ui.recipe.adapter.RecipeAdapter.ViewHolder holder, int position) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/siridhanya/hub/ui/recipe/adapter/RecipeAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/siridhanya/hub/data/model/Recipe;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "app_debug"})
    public static final class DiffCallback extends androidx.recyclerview.widget.DiffUtil.ItemCallback<com.siridhanya.hub.data.model.Recipe> {
        
        public DiffCallback() {
            super();
        }
        
        @java.lang.Override()
        public boolean areItemsTheSame(@org.jetbrains.annotations.NotNull()
        com.siridhanya.hub.data.model.Recipe oldItem, @org.jetbrains.annotations.NotNull()
        com.siridhanya.hub.data.model.Recipe newItem) {
            return false;
        }
        
        @java.lang.Override()
        public boolean areContentsTheSame(@org.jetbrains.annotations.NotNull()
        com.siridhanya.hub.data.model.Recipe oldItem, @org.jetbrains.annotations.NotNull()
        com.siridhanya.hub.data.model.Recipe newItem) {
            return false;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/siridhanya/hub/ui/recipe/adapter/RecipeAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/siridhanya/hub/databinding/ItemRecipeCardBinding;", "(Lcom/siridhanya/hub/ui/recipe/adapter/RecipeAdapter;Lcom/siridhanya/hub/databinding/ItemRecipeCardBinding;)V", "bind", "", "recipe", "Lcom/siridhanya/hub/data/model/Recipe;", "app_debug"})
    public final class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.siridhanya.hub.databinding.ItemRecipeCardBinding binding = null;
        
        public ViewHolder(@org.jetbrains.annotations.NotNull()
        com.siridhanya.hub.databinding.ItemRecipeCardBinding binding) {
            super(null);
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.siridhanya.hub.data.model.Recipe recipe) {
        }
    }
}