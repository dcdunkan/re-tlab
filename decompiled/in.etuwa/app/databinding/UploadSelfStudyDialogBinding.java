package in.etuwa.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import in.etuwa.app.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class UploadSelfStudyDialogBinding extends ViewDataBinding {
    public final LinearLayout assiCard;
    public final TextView assiDismiss;
    public final TextView assiSelect;
    public final TextView assiUpload;
    public final TextView fileName;
    public final EditText linkInput;
    public final ProgressBar loader;
    public final TextView progressText;
    public final LinearLayout progressView;
    public final ProgressBar uploadProgressbar;

    protected UploadSelfStudyDialogBinding(Object _bindingComponent, View _root, int _localFieldCount, LinearLayout assiCard, TextView assiDismiss, TextView assiSelect, TextView assiUpload, TextView fileName, EditText linkInput, ProgressBar loader, TextView progressText, LinearLayout progressView, ProgressBar uploadProgressbar) {
        super(_bindingComponent, _root, _localFieldCount);
        this.assiCard = assiCard;
        this.assiDismiss = assiDismiss;
        this.assiSelect = assiSelect;
        this.assiUpload = assiUpload;
        this.fileName = fileName;
        this.linkInput = linkInput;
        this.loader = loader;
        this.progressText = progressText;
        this.progressView = progressView;
        this.uploadProgressbar = uploadProgressbar;
    }

    public static UploadSelfStudyDialogBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UploadSelfStudyDialogBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (UploadSelfStudyDialogBinding) ViewDataBinding.inflateInternal(inflater, R.layout.upload_self_study_dialog, root, attachToRoot, component);
    }

    public static UploadSelfStudyDialogBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UploadSelfStudyDialogBinding inflate(LayoutInflater inflater, Object component) {
        return (UploadSelfStudyDialogBinding) ViewDataBinding.inflateInternal(inflater, R.layout.upload_self_study_dialog, null, false, component);
    }

    public static UploadSelfStudyDialogBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UploadSelfStudyDialogBinding bind(View view, Object component) {
        return (UploadSelfStudyDialogBinding) bind(component, view, R.layout.upload_self_study_dialog);
    }
}