package in.etuwa.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import in.etuwa.app.R;
import in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentHostelNewPartialBinding extends ViewDataBinding {

    @Bindable
    protected HostelNewPartialViewModel mHostelNewViewModel;
    public final MaterialCardView payBtnLyt;
    public final MaterialButton payFeeEngnrBtn;
    public final MaterialButton payOnlineBtn;
    public final MaterialButton receiptBtn;
    public final RecyclerView rvAdmission;
    public final RecyclerView rvAdmissionHistory;
    public final RecyclerView rvMonthly;
    public final RecyclerView rvMonthlyHistory;
    public final RecyclerView rvReceipts;
    public final SwipeRefreshLayout swipeLayout;
    public final SwipeRefreshLayout swipeLayoutHistory;
    public final SwipeRefreshLayout swipeReceiptLayout;
    public final TextView tvFeeEngnrTotal;

    public abstract void setHostelNewViewModel(HostelNewPartialViewModel hostelNewViewModel);

    protected FragmentHostelNewPartialBinding(Object _bindingComponent, View _root, int _localFieldCount, MaterialCardView payBtnLyt, MaterialButton payFeeEngnrBtn, MaterialButton payOnlineBtn, MaterialButton receiptBtn, RecyclerView rvAdmission, RecyclerView rvAdmissionHistory, RecyclerView rvMonthly, RecyclerView rvMonthlyHistory, RecyclerView rvReceipts, SwipeRefreshLayout swipeLayout, SwipeRefreshLayout swipeLayoutHistory, SwipeRefreshLayout swipeReceiptLayout, TextView tvFeeEngnrTotal) {
        super(_bindingComponent, _root, _localFieldCount);
        this.payBtnLyt = payBtnLyt;
        this.payFeeEngnrBtn = payFeeEngnrBtn;
        this.payOnlineBtn = payOnlineBtn;
        this.receiptBtn = receiptBtn;
        this.rvAdmission = rvAdmission;
        this.rvAdmissionHistory = rvAdmissionHistory;
        this.rvMonthly = rvMonthly;
        this.rvMonthlyHistory = rvMonthlyHistory;
        this.rvReceipts = rvReceipts;
        this.swipeLayout = swipeLayout;
        this.swipeLayoutHistory = swipeLayoutHistory;
        this.swipeReceiptLayout = swipeReceiptLayout;
        this.tvFeeEngnrTotal = tvFeeEngnrTotal;
    }

    public HostelNewPartialViewModel getHostelNewViewModel() {
        return this.mHostelNewViewModel;
    }

    public static FragmentHostelNewPartialBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentHostelNewPartialBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (FragmentHostelNewPartialBinding) ViewDataBinding.inflateInternal(inflater, R.layout.fragment_hostel_new_partial, root, attachToRoot, component);
    }

    public static FragmentHostelNewPartialBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentHostelNewPartialBinding inflate(LayoutInflater inflater, Object component) {
        return (FragmentHostelNewPartialBinding) ViewDataBinding.inflateInternal(inflater, R.layout.fragment_hostel_new_partial, null, false, component);
    }

    public static FragmentHostelNewPartialBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentHostelNewPartialBinding bind(View view, Object component) {
        return (FragmentHostelNewPartialBinding) bind(component, view, R.layout.fragment_hostel_new_partial);
    }
}