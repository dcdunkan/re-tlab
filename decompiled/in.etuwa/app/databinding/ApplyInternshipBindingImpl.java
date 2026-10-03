package in.etuwa.app.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import in.etuwa.app.R;
import in.etuwa.app.ui.internship.apply.ApplyInternshipViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class ApplyInternshipBindingImpl extends ApplyInternshipBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;
    private final FrameLayout mboundView1;
    private final ViewProgressBarBinding mboundView11;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.apply_company_layout, 3);
        sparseIntArray.put(R.id.et_assigned_to, 4);
        sparseIntArray.put(R.id.spinner_company_names, 5);
        sparseIntArray.put(R.id.add_company_btn, 6);
        sparseIntArray.put(R.id.other_company_layout, 7);
        sparseIntArray.put(R.id.et_company, 8);
        sparseIntArray.put(R.id.close_company_btn, 9);
        sparseIntArray.put(R.id.internshipFromDate, 10);
        sparseIntArray.put(R.id.internshipToDate, 11);
        sparseIntArray.put(R.id.apply_internship_btn, 12);
        sparseIntArray.put(R.id.add_company_layout, 13);
        sparseIntArray.put(R.id.et_company_name, 14);
        sparseIntArray.put(R.id.comnt_layout, 15);
        sparseIntArray.put(R.id.et_company_address, 16);
        sparseIntArray.put(R.id.verified_layout, 17);
        sparseIntArray.put(R.id.cancel_btn, 18);
        sparseIntArray.put(R.id.add_btn, 19);
    }

    public ApplyInternshipBindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 20, sIncludes, sViewsWithIds));
    }

    private ApplyInternshipBindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (MaterialButton) bindings[19], (MaterialButton) bindings[6], (LinearLayout) bindings[13], (LinearLayout) bindings[3], (MaterialButton) bindings[12], (MaterialButton) bindings[18], (MaterialButton) bindings[9], (TextInputLayout) bindings[15], (EditText) bindings[4], (TextInputEditText) bindings[8], (TextInputEditText) bindings[16], (TextInputEditText) bindings[14], (TextView) bindings[10], (TextView) bindings[11], (LinearLayout) bindings[7], (Spinner) bindings[5], (LinearLayout) bindings[17]);
        this.mDirtyFlags = -1L;
        FrameLayout frameLayout = (FrameLayout) bindings[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) bindings[1];
        this.mboundView1 = frameLayout2;
        frameLayout2.setTag(null);
        Object obj = bindings[2];
        this.mboundView11 = obj != null ? ViewProgressBarBinding.bind((View) obj) : null;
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
        if (24 != variableId) {
            return false;
        }
        setApplyInternshipViewModel((ApplyInternshipViewModel) variable);
        return true;
    }

    @Override // in.etuwa.app.databinding.ApplyInternshipBinding
    public void setApplyInternshipViewModel(ApplyInternshipViewModel ApplyInternshipViewModel) {
        this.mApplyInternshipViewModel = ApplyInternshipViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }
}