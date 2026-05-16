package com.siridhanya.hub.data.model;

/**
 * Represents a millet-based recipe with Kannada instructions
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b.\b\u0086\b\u0018\u00002\u00020\u0001:\u0001CB\u009f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\u0002\u0010\u0017J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u000eH\u00c6\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u00c6\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u00c6\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u00c6\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u00c6\u0003J\t\u00104\u001a\u00020\u0003H\u00c6\u0003J\t\u00105\u001a\u00020\u0016H\u00c6\u0003J\t\u00106\u001a\u00020\u0005H\u00c6\u0003J\t\u00107\u001a\u00020\u0005H\u00c6\u0003J\t\u00108\u001a\u00020\u0005H\u00c6\u0003J\t\u00109\u001a\u00020\u0005H\u00c6\u0003J\t\u0010:\u001a\u00020\u0005H\u00c6\u0003J\t\u0010;\u001a\u00020\u0003H\u00c6\u0003J\t\u0010<\u001a\u00020\u0003H\u00c6\u0003J\t\u0010=\u001a\u00020\u0003H\u00c6\u0003J\u00c1\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u00c6\u0001J\u0013\u0010?\u001a\u00020\u00162\b\u0010@\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010A\u001a\u00020\u0003H\u00d6\u0001J\t\u0010B\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010#\"\u0004\b$\u0010%R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001f\u00a8\u0006D"}, d2 = {"Lcom/siridhanya/hub/data/model/Recipe;", "", "id", "", "nameKannada", "", "nameEnglish", "milletType", "milletTypeKannada", "description", "prepTimeMinutes", "cookTimeMinutes", "servings", "difficulty", "Lcom/siridhanya/hub/data/model/Recipe$Difficulty;", "ingredients", "", "stepsKannada", "stepsEnglish", "healthTags", "imageRes", "isSaved", "", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILcom/siridhanya/hub/data/model/Recipe$Difficulty;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;IZ)V", "getCookTimeMinutes", "()I", "getDescription", "()Ljava/lang/String;", "getDifficulty", "()Lcom/siridhanya/hub/data/model/Recipe$Difficulty;", "getHealthTags", "()Ljava/util/List;", "getId", "getImageRes", "getIngredients", "()Z", "setSaved", "(Z)V", "getMilletType", "getMilletTypeKannada", "getNameEnglish", "getNameKannada", "getPrepTimeMinutes", "getServings", "getStepsEnglish", "getStepsKannada", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "Difficulty", "app_debug"})
public final class Recipe {
    private final int id = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String nameKannada = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String nameEnglish = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String milletType = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String milletTypeKannada = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String description = null;
    private final int prepTimeMinutes = 0;
    private final int cookTimeMinutes = 0;
    private final int servings = 0;
    @org.jetbrains.annotations.NotNull()
    private final com.siridhanya.hub.data.model.Recipe.Difficulty difficulty = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> ingredients = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> stepsKannada = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> stepsEnglish = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> healthTags = null;
    private final int imageRes = 0;
    private boolean isSaved;
    
    public Recipe(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String nameKannada, @org.jetbrains.annotations.NotNull()
    java.lang.String nameEnglish, @org.jetbrains.annotations.NotNull()
    java.lang.String milletType, @org.jetbrains.annotations.NotNull()
    java.lang.String milletTypeKannada, @org.jetbrains.annotations.NotNull()
    java.lang.String description, int prepTimeMinutes, int cookTimeMinutes, int servings, @org.jetbrains.annotations.NotNull()
    com.siridhanya.hub.data.model.Recipe.Difficulty difficulty, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> ingredients, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> stepsKannada, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> stepsEnglish, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> healthTags, int imageRes, boolean isSaved) {
        super();
    }
    
    public final int getId() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getNameKannada() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getNameEnglish() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getMilletType() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getMilletTypeKannada() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDescription() {
        return null;
    }
    
    public final int getPrepTimeMinutes() {
        return 0;
    }
    
    public final int getCookTimeMinutes() {
        return 0;
    }
    
    public final int getServings() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.siridhanya.hub.data.model.Recipe.Difficulty getDifficulty() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getIngredients() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getStepsKannada() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getStepsEnglish() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getHealthTags() {
        return null;
    }
    
    public final int getImageRes() {
        return 0;
    }
    
    public final boolean isSaved() {
        return false;
    }
    
    public final void setSaved(boolean p0) {
    }
    
    public final int component1() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.siridhanya.hub.data.model.Recipe.Difficulty component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component12() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component13() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component14() {
        return null;
    }
    
    public final int component15() {
        return 0;
    }
    
    public final boolean component16() {
        return false;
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
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    public final int component7() {
        return 0;
    }
    
    public final int component8() {
        return 0;
    }
    
    public final int component9() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.siridhanya.hub.data.model.Recipe copy(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String nameKannada, @org.jetbrains.annotations.NotNull()
    java.lang.String nameEnglish, @org.jetbrains.annotations.NotNull()
    java.lang.String milletType, @org.jetbrains.annotations.NotNull()
    java.lang.String milletTypeKannada, @org.jetbrains.annotations.NotNull()
    java.lang.String description, int prepTimeMinutes, int cookTimeMinutes, int servings, @org.jetbrains.annotations.NotNull()
    com.siridhanya.hub.data.model.Recipe.Difficulty difficulty, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> ingredients, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> stepsKannada, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> stepsEnglish, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> healthTags, int imageRes, boolean isSaved) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/siridhanya/hub/data/model/Recipe$Difficulty;", "", "(Ljava/lang/String;I)V", "EASY", "MEDIUM", "HARD", "app_debug"})
    public static enum Difficulty {
        /*public static final*/ EASY /* = new EASY() */,
        /*public static final*/ MEDIUM /* = new MEDIUM() */,
        /*public static final*/ HARD /* = new HARD() */;
        
        Difficulty() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.siridhanya.hub.data.model.Recipe.Difficulty> getEntries() {
            return null;
        }
    }
}