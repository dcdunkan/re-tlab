package in.etuwa.app.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import in.etuwa.app.R;
import in.etuwa.app.ui.profile.personaldetails.PersonalDetailsViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class DialogPersonalDetailsBindingImpl extends DialogPersonalDetailsBinding {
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
        sparseIntArray.put(R.id.admission_no, 1);
        sparseIntArray.put(R.id.gender, 2);
        sparseIntArray.put(R.id.dob, 3);
        sparseIntArray.put(R.id.reg_no, 4);
        sparseIntArray.put(R.id.blood_group, 5);
        sparseIntArray.put(R.id.aadhar_no, 6);
        sparseIntArray.put(R.id.abc_id_btn, 7);
        sparseIntArray.put(R.id.abc_id, 8);
        sparseIntArray.put(R.id.edit_btn, 9);
    }

    public DialogPersonalDetailsBindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 10, sIncludes, sViewsWithIds));
    }

    private DialogPersonalDetailsBindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (TextView) bindings[6], (TextView) bindings[8], (LinearLayout) bindings[7], (TextView) bindings[1], (TextView) bindings[5], (TextView) bindings[3], (ImageView) bindings[9], (TextView) bindings[2], (TextView) bindings[4]);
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
        if (163 != variableId) {
            return false;
        }
        setPersonalDetailsViewModel((PersonalDetailsViewModel) variable);
        return true;
    }

    @Override // in.etuwa.app.databinding.DialogPersonalDetailsBinding
    public void setPersonalDetailsViewModel(PersonalDetailsViewModel PersonalDetailsViewModel) {
        this.mPersonalDetailsViewModel = PersonalDetailsViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }
}