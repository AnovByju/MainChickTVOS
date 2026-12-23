.class public final synthetic Lcom/ansub/tvhome/MainActivity$2$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f$0:Lcom/ansub/tvhome/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/ansub/tvhome/MainActivity;)V
    .registers 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$2$$ExternalSyntheticLambda0;->f$0:Lcom/ansub/tvhome/MainActivity;

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 2

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$2$$ExternalSyntheticLambda0;->f$0:Lcom/ansub/tvhome/MainActivity;

    invoke-static {v0}, Lcom/ansub/tvhome/MainActivity$2;->lambda$onCapabilitiesChanged$2(Lcom/ansub/tvhome/MainActivity;)V

    return-void
.end method
