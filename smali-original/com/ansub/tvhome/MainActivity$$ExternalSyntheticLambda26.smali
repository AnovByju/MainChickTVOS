.class public final synthetic Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda26;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lcom/ansub/tvhome/MainActivity$Icon;


# instance fields
.field public final synthetic f$0:Lcom/ansub/tvhome/MainActivity;

.field public final synthetic f$1:Landroid/content/pm/PackageManager;

.field public final synthetic f$2:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lcom/ansub/tvhome/MainActivity;Landroid/content/pm/PackageManager;Ljava/util/List;)V
    .registers 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda26;->f$0:Lcom/ansub/tvhome/MainActivity;

    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda26;->f$1:Landroid/content/pm/PackageManager;

    iput-object p3, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda26;->f$2:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final at(I)Landroid/graphics/drawable/Drawable;
    .registers 5

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda26;->f$0:Lcom/ansub/tvhome/MainActivity;

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda26;->f$1:Landroid/content/pm/PackageManager;

    iget-object v2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda26;->f$2:Ljava/util/List;

    invoke-virtual {v0, v1, v2, p1}, Lcom/ansub/tvhome/MainActivity;->lambda$showAddMenu$39$com-ansub-tvhome-MainActivity(Landroid/content/pm/PackageManager;Ljava/util/List;I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    return-object p1
.end method
