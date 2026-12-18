# R8 Code & Package Obfuscation
-repackageclasses 'o'
-allowaccessmodification
-renamesourcefileattribute SourceFile

# Strip verbose, debug, info, and warning Android logs from release bytecode
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int d(...);
    public static int i(...);
    public static int w(...);
}

# Preserve @Keep annotated Firestore models and public serialization members
-keep @androidx.annotation.Keep class * { *; }
-keepclassmembers @androidx.annotation.Keep class * { *; }

# Keep AndroidX Credential Manager / Firebase reflection metadata
-keepattributes Signature,*Annotation*,EnclosingMethod,InnerClasses
-dontwarn org.slf4j.**

