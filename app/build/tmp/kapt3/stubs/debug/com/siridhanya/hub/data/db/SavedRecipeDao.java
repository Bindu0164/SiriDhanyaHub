package com.siridhanya.hub.data.db;

/**
 * DAO for saved recipe CRUD operations
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\'J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\u0011"}, d2 = {"Lcom/siridhanya/hub/data/db/SavedRecipeDao;", "", "getAllSaved", "Landroidx/lifecycle/LiveData;", "", "Lcom/siridhanya/hub/data/db/SavedRecipeEntity;", "getAllSavedIds", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSaved", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "", "recipe", "(Lcom/siridhanya/hub/data/db/SavedRecipeEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unsave", "app_debug"})
@androidx.room.Dao()
public abstract interface SavedRecipeDao {
    
    @androidx.room.Query(value = "SELECT * FROM saved_recipes ORDER BY savedAt DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.siridhanya.hub.data.db.SavedRecipeEntity>> getAllSaved();
    
    @androidx.room.Query(value = "SELECT recipeId FROM saved_recipes")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllSavedIds(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<java.lang.Integer>> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object save(@org.jetbrains.annotations.NotNull()
    com.siridhanya.hub.data.db.SavedRecipeEntity recipe, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM saved_recipes WHERE recipeId = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object unsave(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM saved_recipes WHERE recipeId = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object isSaved(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
}