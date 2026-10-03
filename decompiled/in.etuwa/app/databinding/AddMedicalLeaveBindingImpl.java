package in.etuwa.app.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import in.etuwa.app.R;
import in.etuwa.app.ui.leave.medical.add.AddMedicalLeaveViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class AddMedicalLeaveBindingImpl extends AddMedicalLeaveBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.loader, 1);
        sparseIntArray.put(R.id.progress_view, 2);
        sparseIntArray.put(R.id.upload_progressbar, 3);
        sparseIntArray.put(R.id.progress_text, 4);
        sparseIntArray.put(R.id.completion_card, 5);
        sparseIntArray.put(R.id.et_reason, 6);
        sparseIntArray.put(R.id.fromDate, 7);
        sparseIntArray.put(R.id.toDate, 8);
        sparseIntArray.put(R.id.completion_file_name, 9);
        sparseIntArray.put(R.id.completion_select, 10);
        sparseIntArray.put(R.id.apply_btn, 11);
    }

    public AddMedicalLeaveBindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 12, sIncludes, sViewsWithIds));
    }

    private AddMedicalLeaveBindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (TextView) bindings[11], (LinearLayout) bindings[5], (TextView) bindings[9], (TextView) bindings[10], (TextInputEditText) bindings[6], (TextView) bindings[7], (ProgressBar) bindings[1], (TextView) bindings[4], (LinearLayout) bindings[2], (TextView) bindings[8], (ProgressBar) bindings[3]);
        this.mDirtyFlags = -1L;
        FrameLayout frameLayout = (FrameLayout) bindings[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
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
        if (12 != variableId) {
            return false;
        }
        setAddMedicalLeaveViewModel((AddMedicalLeaveViewModel) variable);
        return true;
    }

    @Override // in.etuwa.app.databinding.AddMedicalLeaveBinding
    public void setAddMedicalLeaveViewModel(AddMedicalLeaveViewModel AddMedicalLeaveViewModel) {
        this.mAddMedicalLeaveViewModel = AddMedicalLeaveViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }
}