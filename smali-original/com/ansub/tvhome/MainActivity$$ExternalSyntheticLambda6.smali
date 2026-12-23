.class public final synthetic Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda6;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic f$0:Landroid/app/Dialog;

.field public final synthetic f$1:Lcom/ansub/tvhome/MainActivity$Pick;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Dialog;Lcom/ansub/tvhome/MainActivity$Pick;)V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda6;->f$0:Landroid/app/Dialog;

    iput-object p2, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda6;->f$1:Lcom/ansub/tvhome/MainActivity$Pick;

    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .registers 13

    iget-object v0, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda6;->f$0:Landroid/app/Dialog;

    iget-object v1, p0, Lcom/ansub/tvhome/MainActivity$$ExternalSyntheticLambda6;->f$1:Lcom/ansub/tvhome/MainActivity$Pick;

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move-wide v5, p4

    invoke-static/range {v0 .. v6}, Lcom/ansub/tvhome/MainActivity;->lambda$panel$25(Landroid/app/Dialog;Lcom/ansub/tvhome/MainActivity$Pick;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    return-void
.end method
