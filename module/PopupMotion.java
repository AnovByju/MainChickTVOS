package com.ansub.tvhome;
import android.app.Dialog;
import android.app.AlertDialog;
import android.content.Context;
import android.view.Window;
/** Platform window animator provides enter/exit for ordinary dialogs without blocking input. */
public final class PopupMotion {
  private PopupMotion(){}
  public static void show(Dialog d){Window w=d.getWindow();if(w!=null)w.setWindowAnimations(android.R.style.Animation_Dialog);d.show();UiSound.attach(d);}
  public static class Builder extends AlertDialog.Builder {
    public Builder(Context c){super(c);}
    @Override public AlertDialog show(){AlertDialog d=create();PopupMotion.show(d);return d;}
  }
}
