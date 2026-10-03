package in.etuwa.app.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.card.MaterialCardView;
import in.etuwa.app.R;
import in.etuwa.app.ui.videoclass.VideoClassViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class VideoClassFragmentBindingImpl extends VideoClassFragmentBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ViewProgressBarBinding mboundView0;
    private final CoordinatorLayout mboundView01;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.ivSearch, 3);
        sparseIntArray.put(R.id.fab_video_semester, 4);
        sparseIntArray.put(R.id.search_card, 5);
        sparseIntArray.put(R.id.search_input, 6);
        sparseIntArray.put(R.id.ivClearSearch, 7);
        sparseIntArray.put(R.id.video_filter_card, 8);
        sparseIntArray.put(R.id.spinner_sem, 9);
        sparseIntArray.put(R.id.swipe_layout, 10);
        sparseIntArray.put(R.id.rv_videos, 11);
    }

    public VideoClassFragmentBindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 12, sIncludes, sViewsWithIds));
    }

    private VideoClassFragmentBindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (ImageView) bindings[4], (ImageView) bindings[7], (ImageView) bindings[3], (RecyclerView) bindings[11], (CardView) bindings[5], (EditText) bindings[6], (Spinner) bindings[9], (SwipeRefreshLayout) bindings[10], (TextView) bindings[2], (MaterialCardView) bindings[8]);
        this.mDirtyFlags = -1L;
        Object obj = bindings[1];
        this.mboundView0 = obj != null ? ViewProgressBarBinding.bind((View) obj) : null;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) bindings[0];
        this.mboundView01 = coordinatorLayout;
        coordinatorLayout.setTag(null);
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
        if (249 != variableId) {
            return false;
        }
        setVideoClassViewModel((VideoClassViewModel) variable);
        return true;
    }

    @Override // in.etuwa.app.databinding.VideoClassFragmentBinding
    public void setVideoClassViewModel(VideoClassViewModel VideoClassViewModel) {
        this.mVideoClassViewModel = VideoClassViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }
}