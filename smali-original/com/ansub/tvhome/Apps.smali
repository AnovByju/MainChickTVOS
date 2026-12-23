.class final Lcom/ansub/tvhome/Apps;
.super Ljava/lang/Object;
.source "Apps.java"


# static fields
.field static final LIST:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/String;

    .line 2
    sput-object v0, Lcom/ansub/tvhome/Apps;->LIST:[Ljava/lang/String;

    return-void
.end method

.method constructor <init>()V
    .registers 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
