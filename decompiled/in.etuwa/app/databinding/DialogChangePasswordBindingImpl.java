package in.etuwa.app.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;
import in.etuwa.app.R;
import in.etuwa.app.ui.changepassword.ChangePasswordViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class DialogChangePasswordBindingImpl extends DialogChangePasswordBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ScrollView mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.et_current_password, 1);
        sparseIntArray.put(R.id.iv_current_password_eye, 2);
        sparseIntArray.put(R.id.et_new_password, 3);
        sparseIntArray.put(R.id.iv_new_password_eye, 4);
        sparseIntArray.put(R.id.et_confirm_pass, 5);
        sparseIntArray.put(R.id.iv_confirm_password_eye, 6);
        sparseIntArray.put(R.id.change_pass_btn, 7);
    }

    public DialogChangePasswordBindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 8, sIncludes, sViewsWithIds));
    }

    private DialogChangePasswordBindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (MaterialButton) bindings[7], (EditText) bindings[5], (EditText) bindings[1], (EditText) bindings[3], (ImageView) bindings[6], (ImageView) bindings[2], (ImageView) bindings[4]);
        this.mDirtyFlags = -1L;
        ScrollView scrollView = (ScrollView) bindings[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        setRootTag(root);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int variableId, Object variable) {
        if (50 != variableId) {
            return false;
        }
        setChangePasswordDialogViewModel((ChangePasswordViewModel) variable);
        return true;
    }

    @Override // in.etuwa.app.databinding.DialogChangePasswordBinding
    public void setChangePasswordDialogViewModel(ChangePasswordViewModel ChangePasswordDialogViewModel) {
        this.mChangePasswordDialogViewModel = ChangePasswordDialogViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }
}