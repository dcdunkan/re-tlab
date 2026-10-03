package in.etuwa.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import in.etuwa.app.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DialogExamDisclaimerBinding extends ViewDataBinding {
    public final TextView btnNext;
    public final CheckBox cbAgree;
    public final TextView tvDisclaimerContent;

    protected DialogExamDisclaimerBinding(Object _bindingComponent, View _root, int _localFieldCount, TextView btnNext, CheckBox cbAgree, TextView tvDisclaimerContent) {
        super(_bindingComponent, _root, _localFieldCount);
        this.btnNext = btnNext;
        this.cbAgree = cbAgree;
        this.tvDisclaimerContent = tvDisclaimerContent;
    }

    public static DialogExamDisclaimerBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DialogExamDisclaimerBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (DialogExamDisclaimerBinding) ViewDataBinding.inflateInternal(inflater, R.layout.dialog_exam_disclaimer, root, attachToRoot, component);
    }

    public static DialogExamDisclaimerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DialogExamDisclaimerBinding inflate(LayoutInflater inflater, Object component) {
        return (DialogExamDisclaimerBinding) ViewDataBinding.inflateInternal(inflater, R.layout.dialog_exam_disclaimer, null, false, component);
    }

    public static DialogExamDisclaimerBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DialogExamDisclaimerBinding bind(View view, Object component) {
        return (DialogExamDisclaimerBinding) bind(component, view, R.layout.dialog_exam_disclaimer);
    }
}