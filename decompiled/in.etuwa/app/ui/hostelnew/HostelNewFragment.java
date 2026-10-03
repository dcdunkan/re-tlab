package in.etuwa.app.ui.hostelnew;

import android.content.ComponentCallbacks;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.firebase.crashlytics.buildtools.reloc.org.apache.commons.cli.HelpFormatter;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.data.model.hostel.HostelFee;
import in.etuwa.app.data.model.hostelnew.HostelNewAdmission;
import in.etuwa.app.data.model.hostelnew.HostelNewAdmissionResponse;
import in.etuwa.app.data.model.hostelnew.HostelNewHistoryResponse;
import in.etuwa.app.data.model.hostelnew.HostelNewMonthly;
import in.etuwa.app.data.model.hostelnew.HostelNewMonthlyResponse;
import in.etuwa.app.data.model.hostelnew.HostelNewPay;
import in.etuwa.app.data.model.hostelnew.HostelStatusNew;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.FragmentHostelNewBinding;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.ui.hostelnew.confirm.HostelNewConfirmDialog;
import in.etuwa.app.ui.hostelnew.details.HostelNewDetailsDialog;
import in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialAdmissionAdapter;
import in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialMonthlyAdapter;
import in.etuwa.app.ui.leave.student.StudentLeaveAdapter;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: HostelNewFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HostelNewFragment extends BaseFragment implements HostelNewAdmissionAdapter.CallBack, HostelNewMonthlyAdapter.CallBack, HostelNewReceiptAdapter.CallBack, HostelNewDetailsDialog.FeeDetailListner, HostelNewConfirmDialog.FeeDetailListner, HostelNewHistoryAdapter.CallBack, HostelNewHistory2Adapter.CallBack, HostelNewPartialMonthlyAdapter.CallBack, HostelNewPartialAdmissionAdapter.CallBack, HostelNewAdmissionCombinedAdapter.CallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentHostelNewBinding _binding;

    /* JADX INFO: renamed from: adapterAdmission$delegate, reason: from kotlin metadata */
    private final Lazy adapterAdmission;

    /* JADX INFO: renamed from: adapterAdmissionHistory$delegate, reason: from kotlin metadata */
    private final Lazy adapterAdmissionHistory;

    /* JADX INFO: renamed from: adapterAdmissionPartial$delegate, reason: from kotlin metadata */
    private final Lazy adapterAdmissionPartial;

    /* JADX INFO: renamed from: adapterMonthly$delegate, reason: from kotlin metadata */
    private final Lazy adapterMonthly;

    /* JADX INFO: renamed from: adapterMonthlyHistory$delegate, reason: from kotlin metadata */
    private final Lazy adapterMonthlyHistory;

    /* JADX INFO: renamed from: adapterReceipt$delegate, reason: from kotlin metadata */
    private final Lazy adapterReceipt;
    private String date;
    private Integer fine;
    private ArrayList<HostelNewAdmission> hostelAdmission;
    private ArrayList<HostelNewMonthly> hostelMonthly;

    /* JADX INFO: renamed from: hostelNewViewModel$delegate, reason: from kotlin metadata */
    private final Lazy hostelNewViewModel;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private Boolean status;
    private Integer subtotal;

    /* JADX INFO: compiled from: HostelNewFragment.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Status.values().length];
            try {
                iArr[Status.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Status.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Status.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Status.EXCEPTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final HostelNewFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // in.etuwa.app.ui.hostelnew.confirm.HostelNewConfirmDialog.FeeDetailListner
    public void dismiss() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.hostelnew.confirm.HostelNewConfirmDialog.FeeDetailListner
    public void openPaymentPage(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // in.etuwa.app.ui.hostelnew.HostelNewReceiptAdapter.CallBack
    public void receiptDownload(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    @Override // in.etuwa.app.ui.hostelnew.HostelNewAdmissionCombinedAdapter.CallBack
    public void viewAdmissionBtnClickedPartial(int position) {
    }

    public HostelNewFragment() {
        final HostelNewFragment hostelNewFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return hostelNewFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(hostelNewFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.hostelNewViewModel = FragmentViewModelLazyKt.createViewModelLazy(hostelNewFragment, Reflection.getOrCreateKotlinClass(HostelNewViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$special$$inlined$viewModel$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function0.invoke()).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(HostelNewViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final HostelNewFragment hostelNewFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapterMonthly = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<HostelNewMonthlyAdapter>() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.hostelnew.HostelNewMonthlyAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final HostelNewMonthlyAdapter invoke() {
                ComponentCallbacks componentCallbacks = hostelNewFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(HostelNewMonthlyAdapter.class), b2, b3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.adapterAdmission = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<HostelNewAdmissionAdapter>() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.hostelnew.HostelNewAdmissionAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final HostelNewAdmissionAdapter invoke() {
                ComponentCallbacks componentCallbacks = hostelNewFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(HostelNewAdmissionAdapter.class), b4, b5);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode3 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b6 = 0 == true ? 1 : 0;
        final byte b7 = 0 == true ? 1 : 0;
        this.adapterAdmissionPartial = LazyKt.lazy(lazyThreadSafetyMode3, (Function0) new Function0<HostelNewAdmissionCombinedAdapter>() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.hostelnew.HostelNewAdmissionCombinedAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final HostelNewAdmissionCombinedAdapter invoke() {
                ComponentCallbacks componentCallbacks = hostelNewFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(HostelNewAdmissionCombinedAdapter.class), b6, b7);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode4 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b8 = 0 == true ? 1 : 0;
        final byte b9 = 0 == true ? 1 : 0;
        this.adapterReceipt = LazyKt.lazy(lazyThreadSafetyMode4, (Function0) new Function0<HostelNewReceiptAdapter>() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$special$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.hostelnew.HostelNewReceiptAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final HostelNewReceiptAdapter invoke() {
                ComponentCallbacks componentCallbacks = hostelNewFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(HostelNewReceiptAdapter.class), b8, b9);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode5 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b10 = 0 == true ? 1 : 0;
        final byte b11 = 0 == true ? 1 : 0;
        this.adapterAdmissionHistory = LazyKt.lazy(lazyThreadSafetyMode5, (Function0) new Function0<HostelNewHistoryAdapter>() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$special$$inlined$inject$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.hostelnew.HostelNewHistoryAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final HostelNewHistoryAdapter invoke() {
                ComponentCallbacks componentCallbacks = hostelNewFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(HostelNewHistoryAdapter.class), b10, b11);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode6 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b12 = 0 == true ? 1 : 0;
        final byte b13 = 0 == true ? 1 : 0;
        this.adapterMonthlyHistory = LazyKt.lazy(lazyThreadSafetyMode6, (Function0) new Function0<HostelNewHistory2Adapter>() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$special$$inlined$inject$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.hostelnew.HostelNewHistory2Adapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final HostelNewHistory2Adapter invoke() {
                ComponentCallbacks componentCallbacks = hostelNewFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(HostelNewHistory2Adapter.class), b12, b13);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode7 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b14 = 0 == true ? 1 : 0;
        final byte b15 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode7, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$special$$inlined$inject$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = hostelNewFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b14, b15);
            }
        });
        this.hostelAdmission = new ArrayList<>();
        this.hostelMonthly = new ArrayList<>();
        this.status = false;
    }

    private final HostelNewViewModel getHostelNewViewModel() {
        return (HostelNewViewModel) this.hostelNewViewModel.getValue();
    }

    private final HostelNewMonthlyAdapter getAdapterMonthly() {
        return (HostelNewMonthlyAdapter) this.adapterMonthly.getValue();
    }

    private final HostelNewAdmissionAdapter getAdapterAdmission() {
        return (HostelNewAdmissionAdapter) this.adapterAdmission.getValue();
    }

    private final HostelNewAdmissionCombinedAdapter getAdapterAdmissionPartial() {
        return (HostelNewAdmissionCombinedAdapter) this.adapterAdmissionPartial.getValue();
    }

    private final HostelNewReceiptAdapter getAdapterReceipt() {
        return (HostelNewReceiptAdapter) this.adapterReceipt.getValue();
    }

    private final HostelNewHistoryAdapter getAdapterAdmissionHistory() {
        return (HostelNewHistoryAdapter) this.adapterAdmissionHistory.getValue();
    }

    private final HostelNewHistory2Adapter getAdapterMonthlyHistory() {
        return (HostelNewHistory2Adapter) this.adapterMonthlyHistory.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final FragmentHostelNewBinding get_binding() {
        return this._binding;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    public final String getDate() {
        return this.date;
    }

    public final void setDate(String str) {
        this.date = str;
    }

    public final Boolean getStatus() {
        return this.status;
    }

    public final void setStatus(Boolean bool) {
        this.status = bool;
    }

    public final Integer getFine() {
        return this.fine;
    }

    public final void setFine(Integer num) {
        this.fine = num;
    }

    public final Integer getSubtotal() {
        return this.subtotal;
    }

    public final void setSubtotal(Integer num) {
        this.subtotal = num;
    }

    /* JADX INFO: compiled from: HostelNewFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/hostelnew/HostelNewFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/hostelnew/HostelNewFragment;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final HostelNewFragment newInstance() {
            return new HostelNewFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentHostelNewBinding.inflate(inflater, container, false);
        FragmentHostelNewBinding fragmentHostelNewBinding = get_binding();
        if (fragmentHostelNewBinding != null) {
            fragmentHostelNewBinding.setHostelNewViewModel(getHostelNewViewModel());
        }
        FragmentHostelNewBinding fragmentHostelNewBinding2 = get_binding();
        if (fragmentHostelNewBinding2 != null) {
            fragmentHostelNewBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentHostelNewBinding fragmentHostelNewBinding3 = get_binding();
        if (fragmentHostelNewBinding3 != null) {
            return fragmentHostelNewBinding3.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setUp();
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void setUp() {
        RecyclerView recyclerView;
        MaterialButton materialButton;
        MaterialButton materialButton2;
        MaterialButton materialButton3;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle("Hostel Fee");
        }
        hideBaseView();
        FragmentHostelNewBinding fragmentHostelNewBinding = get_binding();
        RecyclerView recyclerView2 = fragmentHostelNewBinding != null ? fragmentHostelNewBinding.rvMonthly : null;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(getAdapterMonthly());
        }
        FragmentHostelNewBinding fragmentHostelNewBinding2 = get_binding();
        RecyclerView recyclerView3 = fragmentHostelNewBinding2 != null ? fragmentHostelNewBinding2.rvAdmission : null;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(getAdapterAdmissionPartial());
        }
        FragmentHostelNewBinding fragmentHostelNewBinding3 = get_binding();
        RecyclerView recyclerView4 = fragmentHostelNewBinding3 != null ? fragmentHostelNewBinding3.rvAdmissionPartial : null;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(getAdapterAdmission());
        }
        FragmentHostelNewBinding fragmentHostelNewBinding4 = get_binding();
        RecyclerView recyclerView5 = fragmentHostelNewBinding4 != null ? fragmentHostelNewBinding4.rvReceipts : null;
        if (recyclerView5 != null) {
            recyclerView5.setAdapter(getAdapterReceipt());
        }
        FragmentHostelNewBinding fragmentHostelNewBinding5 = get_binding();
        RecyclerView recyclerView6 = fragmentHostelNewBinding5 != null ? fragmentHostelNewBinding5.rvAdmissionHistory : null;
        if (recyclerView6 != null) {
            recyclerView6.setAdapter(getAdapterAdmissionHistory());
        }
        FragmentHostelNewBinding fragmentHostelNewBinding6 = get_binding();
        RecyclerView recyclerView7 = fragmentHostelNewBinding6 != null ? fragmentHostelNewBinding6.rvMonthlyHistory : null;
        if (recyclerView7 != null) {
            recyclerView7.setAdapter(getAdapterMonthlyHistory());
        }
        getAdapterMonthly().setCallBack(this);
        getAdapterAdmission().setCallBack(this);
        getAdapterAdmissionPartial().setCallBack(this);
        getPreference().setNewLogin(false);
        if (getPreference().getHasHostelPartial()) {
            FragmentHostelNewBinding fragmentHostelNewBinding7 = get_binding();
            RecyclerView recyclerView8 = fragmentHostelNewBinding7 != null ? fragmentHostelNewBinding7.rvAdmission : null;
            if (recyclerView8 != null) {
                recyclerView8.setVisibility(8);
            }
            FragmentHostelNewBinding fragmentHostelNewBinding8 = get_binding();
            recyclerView = fragmentHostelNewBinding8 != null ? fragmentHostelNewBinding8.rvAdmissionPartial : null;
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
        } else {
            FragmentHostelNewBinding fragmentHostelNewBinding9 = get_binding();
            RecyclerView recyclerView9 = fragmentHostelNewBinding9 != null ? fragmentHostelNewBinding9.rvAdmission : null;
            if (recyclerView9 != null) {
                recyclerView9.setVisibility(0);
            }
            FragmentHostelNewBinding fragmentHostelNewBinding10 = get_binding();
            recyclerView = fragmentHostelNewBinding10 != null ? fragmentHostelNewBinding10.rvAdmissionPartial : null;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
        }
        getHostelNewViewModel().getHostelStatus();
        listenAdmissionResponse();
        listenMonthlyResponse();
        listenHistoryResponse();
        listenPayResponse();
        listenStatusResponse();
        final HashMap map = new HashMap();
        final HashMap map2 = new HashMap();
        getHostelNewViewModel().getHostelAdmissionFee();
        getHostelNewViewModel().getHostelMonthlyFee();
        getHostelNewViewModel().getHostelHistory();
        FragmentHostelNewBinding fragmentHostelNewBinding11 = get_binding();
        if (fragmentHostelNewBinding11 != null && (materialButton3 = fragmentHostelNewBinding11.payOnlineBtn) != null) {
            materialButton3.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HostelNewFragment.setUp$lambda$0(this.f$0, view);
                }
            });
        }
        FragmentHostelNewBinding fragmentHostelNewBinding12 = get_binding();
        if (fragmentHostelNewBinding12 != null && (materialButton2 = fragmentHostelNewBinding12.receiptBtn) != null) {
            materialButton2.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HostelNewFragment.setUp$lambda$1(this.f$0, view);
                }
            });
        }
        FragmentHostelNewBinding fragmentHostelNewBinding13 = get_binding();
        if (fragmentHostelNewBinding13 == null || (materialButton = fragmentHostelNewBinding13.payFeeEngnrBtn) == null) {
            return;
        }
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HostelNewFragment.setUp$lambda$2(map2, map, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$0(HostelNewFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentHostelNewBinding fragmentHostelNewBinding = this$0.get_binding();
        MaterialButton materialButton = fragmentHostelNewBinding != null ? fragmentHostelNewBinding.payOnlineBtn : null;
        if (materialButton != null) {
            materialButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#4CAF50")));
        }
        FragmentHostelNewBinding fragmentHostelNewBinding2 = this$0.get_binding();
        MaterialButton materialButton2 = fragmentHostelNewBinding2 != null ? fragmentHostelNewBinding2.receiptBtn : null;
        if (materialButton2 != null) {
            materialButton2.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#2077C9")));
        }
        FragmentHostelNewBinding fragmentHostelNewBinding3 = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout = fragmentHostelNewBinding3 != null ? fragmentHostelNewBinding3.swipeLayout : null;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setVisibility(0);
        }
        FragmentHostelNewBinding fragmentHostelNewBinding4 = this$0.get_binding();
        MaterialCardView materialCardView = fragmentHostelNewBinding4 != null ? fragmentHostelNewBinding4.payBtnLyt : null;
        if (materialCardView != null) {
            materialCardView.setVisibility(0);
        }
        FragmentHostelNewBinding fragmentHostelNewBinding5 = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout2 = fragmentHostelNewBinding5 != null ? fragmentHostelNewBinding5.swipeLayoutHistory : null;
        if (swipeRefreshLayout2 == null) {
            return;
        }
        swipeRefreshLayout2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(HostelNewFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentHostelNewBinding fragmentHostelNewBinding = this$0.get_binding();
        MaterialButton materialButton = fragmentHostelNewBinding != null ? fragmentHostelNewBinding.payOnlineBtn : null;
        if (materialButton != null) {
            materialButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#2077C9")));
        }
        FragmentHostelNewBinding fragmentHostelNewBinding2 = this$0.get_binding();
        MaterialButton materialButton2 = fragmentHostelNewBinding2 != null ? fragmentHostelNewBinding2.receiptBtn : null;
        if (materialButton2 != null) {
            materialButton2.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#4CAF50")));
        }
        FragmentHostelNewBinding fragmentHostelNewBinding3 = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout = fragmentHostelNewBinding3 != null ? fragmentHostelNewBinding3.swipeLayout : null;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setVisibility(8);
        }
        FragmentHostelNewBinding fragmentHostelNewBinding4 = this$0.get_binding();
        MaterialCardView materialCardView = fragmentHostelNewBinding4 != null ? fragmentHostelNewBinding4.payBtnLyt : null;
        if (materialCardView != null) {
            materialCardView.setVisibility(8);
        }
        FragmentHostelNewBinding fragmentHostelNewBinding5 = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout2 = fragmentHostelNewBinding5 != null ? fragmentHostelNewBinding5.swipeLayoutHistory : null;
        if (swipeRefreshLayout2 == null) {
            return;
        }
        swipeRefreshLayout2.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$2(HashMap feeReceipt, HashMap feeCollection, HostelNewFragment this$0, View view) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        int i;
        String str13;
        String str14;
        String str15;
        String str16;
        int i2;
        int i3;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        feeCollection = feeCollection;
        Intrinsics.checkNotNullParameter(feeReceipt, "$feeReceipt");
        Intrinsics.checkNotNullParameter(feeCollection, "$feeCollection");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        feeReceipt.clear();
        feeCollection.clear();
        boolean hasHostelPartial = this$0.getPreference().getHasHostelPartial();
        String str23 = "Total";
        String str24 = "Sub Total";
        String str25 = "Fine";
        String str26 = "HostelFeeReceipt[amount]";
        String str27 = "HostelFeeReceipt[total_amount]";
        String str28 = "HostelFeeReceipt[fine_amount]";
        String str29 = "4";
        String str30 = "Transaction[method]";
        String str31 = "payment";
        String str32 = StudentLeaveAdapter.LEAVE_TYPE_ADVANCE;
        String str33 = "HostelFeeCollection[";
        double balance = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (hasHostelPartial) {
            ArrayList<HostelNewAdmission> items = this$0.getAdapterAdmissionPartial().getItems();
            String str34 = "][";
            this$0.hostelMonthly = this$0.getAdapterMonthly().getItems();
            Iterator<HostelNewAdmission> it = items.iterator();
            while (it.hasNext()) {
                for (HostelFee hostelFee : it.next().getPayment()) {
                    Iterator<HostelNewAdmission> it2 = it;
                    String str35 = str33;
                    if (Intrinsics.areEqual((Object) hostelFee.is_selected(), (Object) true)) {
                        balance += hostelFee.getBalance();
                    }
                    it = it2;
                    str33 = str35;
                }
            }
            String str36 = str33;
            int size = this$0.hostelMonthly.size();
            int i4 = 0;
            int fine = 0;
            while (i4 < size) {
                int i5 = size;
                if (this$0.hostelMonthly.get(i4).is_selected()) {
                    balance += (double) this$0.hostelMonthly.get(i4).getBalance();
                    fine += this$0.hostelMonthly.get(i4).getFine();
                }
                i4++;
                size = i5;
                str27 = str27;
                str28 = str28;
            }
            String str37 = str27;
            String str38 = str28;
            Iterator<HostelNewAdmission> it3 = items.iterator();
            while (it3.hasNext()) {
                HostelNewAdmission next = it3.next();
                Iterator<HostelFee> it4 = next.getPayment().iterator();
                while (it4.hasNext()) {
                    HostelFee next2 = it4.next();
                    it3 = it3;
                    if (!Intrinsics.areEqual((Object) next2.is_selected(), (Object) true) || Intrinsics.areEqual(next2.getName(), str25) || Intrinsics.areEqual(next2.getName(), str24)) {
                        it4 = it4;
                    } else if (Intrinsics.areEqual(next2.getName(), str23)) {
                        it3 = it3;
                    } else {
                        HashMap map = feeReceipt;
                        map.put("payment", StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
                        map.put("fee_group_type", StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
                        map.put("Transaction[method]", "4");
                        String str39 = str23;
                        String str40 = str24;
                        String str41 = str25;
                        double amount = ((double) ((int) next2.getAmount())) - (next2.getPayable() + ((double) next2.getPaid()));
                        String str42 = str38;
                        map.put(str42, String.valueOf(amount));
                        String strValueOf = String.valueOf(balance + amount);
                        String str43 = str37;
                        map.put(str43, strValueOf);
                        map.put(str26, String.valueOf(balance));
                        map.put("fine_8", "0");
                        HashMap map2 = feeCollection;
                        int installment = next2.getInstallment();
                        String feegroup_id = next2.getFeegroup_id();
                        String feehead_id = next2.getFeehead_id();
                        String str44 = str26;
                        String str45 = str36;
                        StringBuilder sb = new StringBuilder(str45);
                        sb.append(installment);
                        String str46 = str34;
                        sb.append(str46);
                        sb.append(feegroup_id);
                        sb.append(str46);
                        sb.append(feehead_id);
                        sb.append("][amount]");
                        map2.put(sb.toString(), String.valueOf(next2.getBalance()));
                        map2.put(str45 + next2.getInstallment() + str46 + next2.getFeegroup_id() + str46 + next2.getFeehead_id() + "][feegroup_id]", next2.getFeegroup_id());
                        map2.put(str45 + next2.getInstallment() + str46 + next2.getFeegroup_id() + str46 + next2.getFeehead_id() + "][feehead_id]", next2.getFeehead_id());
                        map2.put(str45 + next2.getInstallment() + str46 + next2.getFeegroup_id() + str46 + next2.getFeehead_id() + "][tenant_id]", next2.getTenant_id());
                        map2.put(str45 + next2.getInstallment() + str46 + next2.getFeegroup_id() + str46 + next2.getFeehead_id() + "][installment]", String.valueOf(next2.getInstallment()));
                        map2.put(str45 + next2.getInstallment() + str46 + next2.getFeegroup_id() + str46 + next2.getFeehead_id() + "][user_id]", next2.getUser_id());
                        map2.put(str45 + next2.getInstallment() + str46 + next2.getFeegroup_id() + str46 + next2.getFeehead_id() + "][status]", String.valueOf(next2.getStatus()));
                        map2.put(str45 + next2.getInstallment() + str46 + next2.getFeegroup_id() + str46 + next2.getFeehead_id() + "][hostel_id]", next2.getHostel_id());
                        map2.put(str45 + next2.getInstallment() + str46 + next2.getFeegroup_id() + str46 + next2.getFeehead_id() + "][month]", next.getM());
                        map2.put(str45 + next2.getInstallment() + str46 + next2.getFeegroup_id() + str46 + next2.getFeehead_id() + "][year]", next.getY());
                        map2.put(str45 + next2.getInstallment() + str46 + next2.getFeegroup_id() + str46 + next2.getFeehead_id() + "][feeheadgroup_id]", next2.getFeeheadgroup_id());
                        map2.put(str45 + next2.getInstallment() + str46 + next2.getFeegroup_id() + str46 + next2.getFeehead_id() + "][scholarship_amount]", String.valueOf(next2.getAdjustment()));
                        str38 = str42;
                        str36 = str45;
                        str26 = str44;
                        str23 = str39;
                        str24 = str40;
                        str25 = str41;
                        str37 = str43;
                        str34 = str46;
                        it4 = it4;
                    }
                }
                feeCollection = feeCollection;
            }
            str2 = str24;
            str5 = str34;
            String str47 = str37;
            str3 = str38;
            String str48 = str26;
            str4 = str36;
            str6 = "4";
            str7 = "Transaction[method]";
            str8 = "payment";
            str9 = StudentLeaveAdapter.LEAVE_TYPE_ADVANCE;
            str = str23;
            str12 = str25;
            i = fine;
            str10 = str47;
            str11 = str48;
        } else {
            String str49 = "HostelFeeReceipt[total_amount]";
            str = "Total";
            str2 = "Sub Total";
            String str50 = "Fine";
            String str51 = "HostelFeeReceipt[amount]";
            str3 = "HostelFeeReceipt[fine_amount]";
            str4 = "HostelFeeCollection[";
            str5 = "][";
            this$0.hostelAdmission = this$0.getAdapterAdmission().getItems();
            this$0.hostelMonthly = this$0.getAdapterMonthly().getItems();
            int size2 = this$0.hostelAdmission.size();
            for (int i6 = 0; i6 < size2; i6++) {
                if (this$0.hostelAdmission.get(i6).is_selected()) {
                    balance += this$0.hostelAdmission.get(i6).getBalance();
                }
            }
            int size3 = this$0.hostelMonthly.size();
            int fine2 = 0;
            for (int i7 = 0; i7 < size3; i7++) {
                if (this$0.hostelMonthly.get(i7).is_selected()) {
                    balance += (double) this$0.hostelMonthly.get(i7).getBalance();
                    fine2 += this$0.hostelMonthly.get(i7).getFine();
                }
            }
            int size4 = this$0.hostelAdmission.size();
            int i8 = 0;
            while (i8 < size4) {
                if (this$0.hostelAdmission.get(i8).is_selected()) {
                    ArrayList<HostelFee> payment = this$0.hostelAdmission.get(i8).getPayment();
                    int size5 = payment.size();
                    HashMap map3 = feeReceipt;
                    map3.put(str31, str32);
                    map3.put("fee_group_type", str32);
                    map3.put(str30, str29);
                    String str52 = str29;
                    double amount2 = ((double) ((int) payment.get(i8).getAmount())) - (payment.get(i8).getPayable() + ((double) payment.get(i8).getPaid()));
                    map3.put(str3, String.valueOf(amount2));
                    str14 = str49;
                    map3.put(str14, String.valueOf(balance + amount2));
                    str15 = str51;
                    map3.put(str15, String.valueOf(balance));
                    map3.put("fine_8", "0");
                    int i9 = 0;
                    while (i9 < size5) {
                        String str53 = str50;
                        if (Intrinsics.areEqual(payment.get(i9).getName(), str53)) {
                            i3 = size4;
                        } else {
                            String str54 = str2;
                            if (Intrinsics.areEqual(payment.get(i9).getName(), str54)) {
                                i3 = size4;
                            } else {
                                i3 = size4;
                                String str55 = str;
                                if (Intrinsics.areEqual(payment.get(i9).getName(), str55)) {
                                    str = str55;
                                } else {
                                    size5 = size5;
                                    HashMap map4 = feeCollection;
                                    str = str55;
                                    str2 = str54;
                                    map4.put(str4 + payment.get(i9).getInstallment() + str5 + payment.get(i9).getFeegroup_id() + str5 + payment.get(i9).getFeehead_id() + "][amount]", String.valueOf(payment.get(i9).getBalance()));
                                    map4.put(str4 + payment.get(i9).getInstallment() + str5 + payment.get(i9).getFeegroup_id() + str5 + payment.get(i9).getFeehead_id() + "][feegroup_id]", payment.get(i9).getFeegroup_id());
                                    map4.put(str4 + payment.get(i9).getInstallment() + str5 + payment.get(i9).getFeegroup_id() + str5 + payment.get(i9).getFeehead_id() + "][feehead_id]", payment.get(i9).getFeehead_id());
                                    map4.put(str4 + payment.get(i9).getInstallment() + str5 + payment.get(i9).getFeegroup_id() + str5 + payment.get(i9).getFeehead_id() + "][tenant_id]", payment.get(i9).getTenant_id());
                                    map4.put(str4 + payment.get(i9).getInstallment() + str5 + payment.get(i9).getFeegroup_id() + str5 + payment.get(i9).getFeehead_id() + "][installment]", String.valueOf(payment.get(i9).getInstallment()));
                                    map4.put(str4 + payment.get(i9).getInstallment() + str5 + payment.get(i9).getFeegroup_id() + str5 + payment.get(i9).getFeehead_id() + "][user_id]", payment.get(i9).getUser_id());
                                    map4.put(str4 + payment.get(i9).getInstallment() + str5 + payment.get(i9).getFeegroup_id() + str5 + payment.get(i9).getFeehead_id() + "][status]", String.valueOf(payment.get(i9).getStatus()));
                                    map4.put(str4 + payment.get(i9).getInstallment() + str5 + payment.get(i9).getFeegroup_id() + str5 + payment.get(i9).getFeehead_id() + "][hostel_id]", payment.get(i9).getHostel_id());
                                    map4.put(str4 + payment.get(i9).getInstallment() + str5 + payment.get(i9).getFeegroup_id() + str5 + payment.get(i9).getFeehead_id() + "][month]", this$0.hostelAdmission.get(i8).getM());
                                    map4.put(str4 + payment.get(i9).getInstallment() + str5 + payment.get(i9).getFeegroup_id() + str5 + payment.get(i9).getFeehead_id() + "][year]", this$0.hostelAdmission.get(i8).getY());
                                    map4.put(str4 + payment.get(i9).getInstallment() + str5 + payment.get(i9).getFeegroup_id() + str5 + payment.get(i9).getFeehead_id() + "][feeheadgroup_id]", payment.get(i9).getFeeheadgroup_id());
                                    map4.put(str4 + payment.get(i9).getInstallment() + str5 + payment.get(i9).getFeegroup_id() + str5 + payment.get(i9).getFeehead_id() + "][scholarship_amount]", String.valueOf(payment.get(i9).getAdjustment()));
                                }
                                i9++;
                                str50 = str53;
                                size4 = i3;
                                size5 = size5;
                                str52 = str52;
                            }
                            str2 = str54;
                        }
                        i9++;
                        str50 = str53;
                        size4 = i3;
                        size5 = size5;
                        str52 = str52;
                    }
                    i2 = size4;
                    str13 = str52;
                    str16 = str50;
                } else {
                    str13 = str29;
                    str14 = str49;
                    str15 = str51;
                    str16 = str50;
                    i2 = size4;
                }
                i8++;
                str51 = str15;
                str50 = str16;
                size4 = i2;
                str31 = str31;
                str29 = str13;
                str32 = str32;
                str49 = str14;
                str30 = str30;
            }
            str6 = str29;
            str7 = str30;
            str8 = str31;
            str9 = str32;
            str10 = str49;
            str11 = str51;
            str12 = str50;
            i = fine2;
        }
        int size6 = this$0.hostelMonthly.size();
        int i10 = 0;
        while (i10 < size6) {
            if (this$0.hostelMonthly.get(i10).is_selected()) {
                ArrayList<HostelFee> payment2 = this$0.hostelMonthly.get(i10).getPayment();
                int size7 = payment2.size();
                HashMap map5 = feeReceipt;
                str21 = str9;
                map5.put(str8, str21);
                map5.put(str7, str6);
                map5.put(str3, String.valueOf(i));
                String str56 = str3;
                map5.put(str10, String.valueOf(balance + ((double) i)));
                map5.put(str11, String.valueOf(balance));
                str19 = str56;
                map5.put("fine_" + this$0.hostelMonthly.get(i10).getYear() + HelpFormatter.DEFAULT_OPT_PREFIX + this$0.hostelMonthly.get(i10).getMonth() + "-01", String.valueOf(this$0.hostelMonthly.get(i10).getFine()));
                int i11 = 0;
                while (i11 < size7) {
                    if (!Intrinsics.areEqual(payment2.get(i11).getName(), str12)) {
                        String str57 = str2;
                        if (Intrinsics.areEqual(payment2.get(i11).getName(), str57)) {
                            str2 = str57;
                        } else {
                            str22 = str;
                            if (Intrinsics.areEqual(payment2.get(i11).getName(), str22)) {
                                str11 = str11;
                                size7 = size7;
                                str2 = str57;
                            } else {
                                HashMap map6 = feeCollection;
                                str11 = str11;
                                size7 = size7;
                                str2 = str57;
                                map6.put(str4 + payment2.get(i11).getInstallment() + str5 + this$0.hostelMonthly.get(i10).getYear() + str5 + this$0.hostelMonthly.get(i10).getMonth() + str5 + payment2.get(i11).getFeehead_id() + "][amount]", String.valueOf(payment2.get(i11).getBalance()));
                                map6.put(str4 + payment2.get(i11).getInstallment() + str5 + this$0.hostelMonthly.get(i10).getYear() + str5 + this$0.hostelMonthly.get(i10).getMonth() + str5 + payment2.get(i11).getFeehead_id() + "][feegroup_id]", payment2.get(i11).getFeegroup_id());
                                map6.put(str4 + payment2.get(i11).getInstallment() + str5 + this$0.hostelMonthly.get(i10).getYear() + str5 + this$0.hostelMonthly.get(i10).getMonth() + str5 + payment2.get(i11).getFeehead_id() + "][feehead_id]", payment2.get(i11).getFeehead_id());
                                map6.put(str4 + payment2.get(i11).getInstallment() + str5 + this$0.hostelMonthly.get(i10).getYear() + str5 + this$0.hostelMonthly.get(i10).getMonth() + str5 + payment2.get(i11).getFeehead_id() + "][feeheadgroup_id]", payment2.get(i11).getFeeheadgroup_id());
                                map6.put(str4 + payment2.get(i11).getInstallment() + str5 + this$0.hostelMonthly.get(i10).getYear() + str5 + this$0.hostelMonthly.get(i10).getMonth() + str5 + payment2.get(i11).getFeehead_id() + "][tenant_id]", payment2.get(i11).getTenant_id());
                                map6.put(str4 + payment2.get(i11).getInstallment() + str5 + this$0.hostelMonthly.get(i10).getYear() + str5 + this$0.hostelMonthly.get(i10).getMonth() + str5 + payment2.get(i11).getFeehead_id() + "][installment]", String.valueOf(payment2.get(i11).getInstallment()));
                                map6.put(str4 + payment2.get(i11).getInstallment() + str5 + this$0.hostelMonthly.get(i10).getYear() + str5 + this$0.hostelMonthly.get(i10).getMonth() + str5 + payment2.get(i11).getFeehead_id() + "][user_id]", payment2.get(i11).getUser_id());
                                map6.put(str4 + payment2.get(i11).getInstallment() + str5 + this$0.hostelMonthly.get(i10).getYear() + str5 + this$0.hostelMonthly.get(i10).getMonth() + str5 + payment2.get(i11).getFeehead_id() + "][status]", String.valueOf(payment2.get(i11).getStatus()));
                                map6.put(str4 + payment2.get(i11).getInstallment() + str5 + this$0.hostelMonthly.get(i10).getYear() + str5 + this$0.hostelMonthly.get(i10).getMonth() + str5 + payment2.get(i11).getFeehead_id() + "][hostel_id]", payment2.get(i11).getHostel_id());
                                map6.put(str4 + payment2.get(i11).getInstallment() + str5 + this$0.hostelMonthly.get(i10).getYear() + str5 + this$0.hostelMonthly.get(i10).getMonth() + str5 + payment2.get(i11).getFeehead_id() + "][month]", this$0.hostelMonthly.get(i10).getMonth());
                                map6.put(str4 + payment2.get(i11).getInstallment() + str5 + this$0.hostelMonthly.get(i10).getYear() + str5 + this$0.hostelMonthly.get(i10).getMonth() + str5 + payment2.get(i11).getFeehead_id() + "][year]", this$0.hostelMonthly.get(i10).getYear());
                                map6.put(str4 + payment2.get(i11).getInstallment() + str5 + this$0.hostelMonthly.get(i10).getYear() + str5 + this$0.hostelMonthly.get(i10).getMonth() + str5 + payment2.get(i11).getFeehead_id() + "][scholarship_amount]", String.valueOf(payment2.get(i11).getAdjustment()));
                            }
                        }
                        i11++;
                        str11 = str11;
                        str10 = str10;
                        size7 = size7;
                        str12 = str12;
                        str = str22;
                    }
                    str22 = str;
                    i11++;
                    str11 = str11;
                    str10 = str10;
                    size7 = size7;
                    str12 = str12;
                    str = str22;
                }
                str17 = str11;
                str18 = str12;
                str20 = str;
            } else {
                str17 = str11;
                str18 = str12;
                str19 = str3;
                str20 = str;
                str21 = str9;
            }
            i10++;
            str9 = str21;
            size6 = size6;
            i = i;
            str3 = str19;
            str11 = str17;
            str10 = str10;
            str12 = str18;
            str = str20;
        }
        System.out.println(feeReceipt);
        System.out.println(feeCollection);
        this$0.getHostelNewViewModel().getHostelPay(feeCollection, feeReceipt);
    }

    private final void listenAdmissionResponse() {
        getHostelNewViewModel().getAdmissionResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HostelNewFragment.listenAdmissionResponse$lambda$4(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenAdmissionResponse$lambda$4(HostelNewFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            HostelNewAdmissionResponse hostelNewAdmissionResponse = (HostelNewAdmissionResponse) resource.getData();
            if (hostelNewAdmissionResponse != null) {
                this$0.showBaseView();
                try {
                    HostelNewAdmissionAdapter adapterAdmission = this$0.getAdapterAdmission();
                    ArrayList<HostelNewAdmission> hostel = hostelNewAdmissionResponse.getHostel();
                    Boolean bool = this$0.status;
                    adapterAdmission.addAdmsnItems(hostel, bool != null ? bool.booleanValue() : false);
                    this$0.getAdapterAdmissionPartial().submitAdmissions(hostelNewAdmissionResponse.getHostel());
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    System.out.println(Unit.INSTANCE);
                    return;
                }
            }
            return;
        }
        if (i == 2) {
            this$0.showProgress();
            return;
        }
        if (i == 3) {
            this$0.hideProgress();
            this$0.showBaseView();
            return;
        }
        if (i != 4) {
            return;
        }
        this$0.hideProgress();
        this$0.showBaseView();
        FragmentHostelNewBinding fragmentHostelNewBinding = this$0.get_binding();
        if (fragmentHostelNewBinding == null || (recyclerView = fragmentHostelNewBinding.rvMonthly) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    private final void listenMonthlyResponse() {
        getHostelNewViewModel().getMonthlyResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HostelNewFragment.listenMonthlyResponse$lambda$6(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenMonthlyResponse$lambda$6(HostelNewFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            HostelNewMonthlyResponse hostelNewMonthlyResponse = (HostelNewMonthlyResponse) resource.getData();
            if (hostelNewMonthlyResponse != null) {
                this$0.showBaseView();
                HostelNewMonthlyAdapter adapterMonthly = this$0.getAdapterMonthly();
                ArrayList<HostelNewMonthly> hostel = hostelNewMonthlyResponse.getHostel();
                Boolean bool = this$0.status;
                Intrinsics.checkNotNull(bool);
                adapterMonthly.addItems(hostel, bool.booleanValue());
                this$0.date = hostelNewMonthlyResponse.getDate();
                return;
            }
            return;
        }
        if (i == 2) {
            this$0.showProgress();
            return;
        }
        if (i == 3) {
            this$0.hideProgress();
            this$0.showBaseView();
            return;
        }
        if (i != 4) {
            return;
        }
        this$0.hideProgress();
        this$0.showBaseView();
        FragmentHostelNewBinding fragmentHostelNewBinding = this$0.get_binding();
        if (fragmentHostelNewBinding == null || (recyclerView = fragmentHostelNewBinding.rvMonthly) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    private final void listenHistoryResponse() {
        getHostelNewViewModel().getHistoryResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HostelNewFragment.listenHistoryResponse$lambda$8(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenHistoryResponse$lambda$8(HostelNewFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            HostelNewHistoryResponse hostelNewHistoryResponse = (HostelNewHistoryResponse) resource.getData();
            if (hostelNewHistoryResponse != null) {
                this$0.showBaseView();
                this$0.getAdapterAdmissionHistory().addItems(hostelNewHistoryResponse.getAdmission_history());
                this$0.getAdapterMonthlyHistory().addItems(hostelNewHistoryResponse.getMonthly_history());
                return;
            }
            return;
        }
        if (i == 2) {
            this$0.showProgress();
            return;
        }
        if (i == 3) {
            this$0.hideProgress();
            this$0.showBaseView();
            return;
        }
        if (i != 4) {
            return;
        }
        this$0.hideProgress();
        this$0.showBaseView();
        FragmentHostelNewBinding fragmentHostelNewBinding = this$0.get_binding();
        if (fragmentHostelNewBinding == null || (recyclerView = fragmentHostelNewBinding.rvMonthly) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    private final void listenPayResponse() {
        getHostelNewViewModel().getHostelPayResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HostelNewFragment.listenPayResponse$lambda$10(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenPayResponse$lambda$10(HostelNewFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            HostelNewPay hostelNewPay = (HostelNewPay) resource.getData();
            if (hostelNewPay != null) {
                this$0.showBaseView();
                System.out.println(hostelNewPay);
                double total_amount = hostelNewPay.getTotal_amount() - ((double) hostelNewPay.getFine());
                FragmentManager childFragmentManager = this$0.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
                HostelNewConfirmDialog hostelNewConfirmDialogNewInstance = HostelNewConfirmDialog.INSTANCE.newInstance(String.valueOf(total_amount), String.valueOf(this$0.fine), String.valueOf(hostelNewPay.getTotal_amount()), hostelNewPay.getUrl());
                hostelNewConfirmDialogNewInstance.setCallBack(this$0);
                hostelNewConfirmDialogNewInstance.show(childFragmentManager, (String) null);
                return;
            }
            return;
        }
        if (i == 2) {
            this$0.showProgress();
            return;
        }
        if (i == 3) {
            this$0.hideProgress();
            this$0.showBaseView();
            return;
        }
        if (i != 4) {
            return;
        }
        this$0.hideProgress();
        this$0.showBaseView();
        FragmentHostelNewBinding fragmentHostelNewBinding = this$0.get_binding();
        if (fragmentHostelNewBinding == null || (recyclerView = fragmentHostelNewBinding.rvMonthly) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    private final void listenStatusResponse() {
        getHostelNewViewModel().getStatusResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.hostelnew.HostelNewFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HostelNewFragment.listenStatusResponse$lambda$12(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenStatusResponse$lambda$12(HostelNewFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            HostelStatusNew hostelStatusNew = (HostelStatusNew) resource.getData();
            if (hostelStatusNew != null) {
                this$0.showBaseView();
                this$0.status = Boolean.valueOf(hostelStatusNew.getAllpayment());
                FragmentHostelNewBinding fragmentHostelNewBinding = this$0.get_binding();
                TextView textView = fragmentHostelNewBinding != null ? fragmentHostelNewBinding.tvFeeEngnrTotal : null;
                if (textView != null) {
                    textView.setText(IdManager.DEFAULT_VERSION_NAME);
                }
                FragmentHostelNewBinding fragmentHostelNewBinding2 = this$0.get_binding();
                MaterialButton materialButton = fragmentHostelNewBinding2 != null ? fragmentHostelNewBinding2.payFeeEngnrBtn : null;
                if (materialButton != null) {
                    materialButton.setVisibility(8);
                }
                this$0.getHostelNewViewModel().getHostelAdmissionFee();
                this$0.getHostelNewViewModel().getHostelMonthlyFee();
                this$0.getHostelNewViewModel().getHostelHistory();
                return;
            }
            return;
        }
        if (i == 2) {
            this$0.showProgress();
            return;
        }
        if (i == 3) {
            this$0.hideProgress();
            this$0.showBaseView();
            return;
        }
        if (i != 4) {
            return;
        }
        this$0.hideProgress();
        this$0.showBaseView();
        FragmentHostelNewBinding fragmentHostelNewBinding3 = this$0.get_binding();
        if (fragmentHostelNewBinding3 == null || (recyclerView = fragmentHostelNewBinding3.rvMonthly) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    @Override // in.etuwa.app.ui.hostelnew.HostelNewAdmissionAdapter.CallBack
    public void viewAdmissionBtnClicked(int position) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        HostelNewDetailsDialog hostelNewDetailsDialogNewInstance = HostelNewDetailsDialog.INSTANCE.newInstance(position, 1);
        hostelNewDetailsDialogNewInstance.setCallBack(this);
        hostelNewDetailsDialogNewInstance.show(childFragmentManager, (String) null);
    }

    @Override // in.etuwa.app.ui.hostelnew.HostelNewMonthlyAdapter.CallBack
    public void viewMonthlyBtnClicked(int position) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        HostelNewDetailsDialog hostelNewDetailsDialogNewInstance = HostelNewDetailsDialog.INSTANCE.newInstance(position, 2);
        hostelNewDetailsDialogNewInstance.setCallBack(this);
        hostelNewDetailsDialogNewInstance.show(childFragmentManager, (String) null);
    }

    @Override // in.etuwa.app.ui.hostelnew.HostelNewAdmissionAdapter.CallBack, in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialAdmissionAdapter.CallBack
    public void feeClickedAdmission() {
        Boolean bool = this.status;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            getAdapterMonthly().unCheckFees();
        }
        this.fine = 0;
        ArrayList<HostelNewAdmission> items = getAdapterAdmission().getItems();
        ArrayList<HostelNewMonthly> items2 = getAdapterMonthly().getItems();
        System.out.println(items);
        System.out.println(items2);
        int size = items.size();
        double balance = 0.0d;
        double balance2 = 0.0d;
        for (int i = 0; i < size; i++) {
            if (items.get(i).is_selected()) {
                balance += items.get(i).getBalance() + ((double) items.get(i).getPayment().get(0).getFine());
                balance2 += items.get(i).getBalance();
                Integer num = this.fine;
                Intrinsics.checkNotNull(num);
                this.fine = Integer.valueOf(num.intValue() + items.get(i).getPayment().get(0).getFine());
            }
        }
        int size2 = items2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (items2.get(i2).is_selected()) {
                balance += (double) (items2.get(i2).getBalance() + items2.get(i2).getFine());
                Integer num2 = this.fine;
                Intrinsics.checkNotNull(num2);
                this.fine = Integer.valueOf(num2.intValue() + items2.get(i2).getFine());
                balance2 += (double) items2.get(i2).getBalance();
            }
        }
        this.subtotal = Integer.valueOf((int) balance2);
        if (balance > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            FragmentHostelNewBinding fragmentHostelNewBinding = get_binding();
            MaterialButton materialButton = fragmentHostelNewBinding != null ? fragmentHostelNewBinding.payFeeEngnrBtn : null;
            if (materialButton != null) {
                materialButton.setVisibility(0);
            }
        } else {
            FragmentHostelNewBinding fragmentHostelNewBinding2 = get_binding();
            MaterialButton materialButton2 = fragmentHostelNewBinding2 != null ? fragmentHostelNewBinding2.payFeeEngnrBtn : null;
            if (materialButton2 != null) {
                materialButton2.setVisibility(8);
            }
        }
        FragmentHostelNewBinding fragmentHostelNewBinding3 = get_binding();
        TextView textView = fragmentHostelNewBinding3 != null ? fragmentHostelNewBinding3.tvFeeEngnrTotal : null;
        if (textView == null) {
            return;
        }
        textView.setText(String.valueOf(balance));
    }

    @Override // in.etuwa.app.ui.hostelnew.HostelNewMonthlyAdapter.CallBack, in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialMonthlyAdapter.CallBack
    public void feeClickedMonthly() {
        double balance;
        double balance2;
        boolean hasHostelPartial = getPreference().getHasHostelPartial();
        Boolean bool = this.status;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            if (hasHostelPartial) {
                getAdapterAdmissionPartial().unCheckFees();
            } else {
                getAdapterAdmission().unCheckFees();
            }
        }
        this.fine = 0;
        ArrayList<HostelNewMonthly> items = getAdapterMonthly().getItems();
        if (hasHostelPartial) {
            Iterator<HostelNewAdmission> it = getAdapterAdmissionPartial().getItems().iterator();
            balance = 0.0d;
            balance2 = 0.0d;
            while (it.hasNext()) {
                for (HostelFee hostelFee : it.next().getPayment()) {
                    if (Intrinsics.areEqual((Object) hostelFee.is_selected(), (Object) true)) {
                        balance += hostelFee.getBalance() + ((double) hostelFee.getFine());
                        balance2 += hostelFee.getBalance();
                        Integer num = this.fine;
                        Intrinsics.checkNotNull(num);
                        this.fine = Integer.valueOf(num.intValue() + hostelFee.getFine());
                    }
                }
            }
        } else {
            ArrayList<HostelNewAdmission> items2 = getAdapterAdmission().getItems();
            int size = items2.size();
            double balance3 = 0.0d;
            double balance4 = 0.0d;
            for (int i = 0; i < size; i++) {
                if (items2.get(i).is_selected()) {
                    balance3 += items2.get(i).getBalance() + ((double) items2.get(i).getPayment().get(0).getFine());
                    balance4 += items2.get(i).getBalance();
                    Integer num2 = this.fine;
                    Intrinsics.checkNotNull(num2);
                    this.fine = Integer.valueOf(num2.intValue() + items2.get(i).getPayment().get(0).getFine());
                }
            }
            balance = balance3;
            balance2 = balance4;
        }
        int size2 = items.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (items.get(i2).is_selected()) {
                balance += (double) (items.get(i2).getBalance() + items.get(i2).getFine());
                Integer num3 = this.fine;
                Intrinsics.checkNotNull(num3);
                this.fine = Integer.valueOf(num3.intValue() + items.get(i2).getFine());
                balance2 += (double) items.get(i2).getBalance();
            }
        }
        this.subtotal = Integer.valueOf((int) balance2);
        if (balance > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            FragmentHostelNewBinding fragmentHostelNewBinding = get_binding();
            MaterialButton materialButton = fragmentHostelNewBinding != null ? fragmentHostelNewBinding.payFeeEngnrBtn : null;
            if (materialButton != null) {
                materialButton.setVisibility(0);
            }
        } else {
            FragmentHostelNewBinding fragmentHostelNewBinding2 = get_binding();
            MaterialButton materialButton2 = fragmentHostelNewBinding2 != null ? fragmentHostelNewBinding2.payFeeEngnrBtn : null;
            if (materialButton2 != null) {
                materialButton2.setVisibility(8);
            }
        }
        FragmentHostelNewBinding fragmentHostelNewBinding3 = get_binding();
        TextView textView = fragmentHostelNewBinding3 != null ? fragmentHostelNewBinding3.tvFeeEngnrTotal : null;
        if (textView == null) {
            return;
        }
        textView.setText(String.valueOf(balance));
    }

    @Override // in.etuwa.app.ui.hostelnew.HostelNewAdmissionCombinedAdapter.CallBack
    public void feeClickedAdmissionPartial() {
        Boolean bool = this.status;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            getAdapterMonthly().unCheckFees();
        }
        this.fine = 0;
        ArrayList<HostelNewAdmission> items = getAdapterAdmissionPartial().getItems();
        ArrayList<HostelNewMonthly> items2 = getAdapterMonthly().getItems();
        Iterator<HostelNewAdmission> it = items.iterator();
        double balance = 0.0d;
        double balance2 = 0.0d;
        while (it.hasNext()) {
            for (HostelFee hostelFee : it.next().getPayment()) {
                if (Intrinsics.areEqual((Object) hostelFee.is_selected(), (Object) true)) {
                    balance += hostelFee.getBalance() + ((double) hostelFee.getFine());
                    balance2 += hostelFee.getBalance();
                    Integer num = this.fine;
                    Intrinsics.checkNotNull(num);
                    this.fine = Integer.valueOf(num.intValue() + hostelFee.getFine());
                }
            }
        }
        int size = items2.size();
        for (int i = 0; i < size; i++) {
            if (items2.get(i).is_selected()) {
                balance += (double) (items2.get(i).getBalance() + items2.get(i).getFine());
                Integer num2 = this.fine;
                Intrinsics.checkNotNull(num2);
                this.fine = Integer.valueOf(num2.intValue() + items2.get(i).getFine());
                balance2 += (double) items2.get(i).getBalance();
            }
        }
        this.subtotal = Integer.valueOf((int) balance2);
        if (balance > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            FragmentHostelNewBinding fragmentHostelNewBinding = get_binding();
            MaterialButton materialButton = fragmentHostelNewBinding != null ? fragmentHostelNewBinding.payFeeEngnrBtn : null;
            if (materialButton != null) {
                materialButton.setVisibility(0);
            }
        } else {
            FragmentHostelNewBinding fragmentHostelNewBinding2 = get_binding();
            MaterialButton materialButton2 = fragmentHostelNewBinding2 != null ? fragmentHostelNewBinding2.payFeeEngnrBtn : null;
            if (materialButton2 != null) {
                materialButton2.setVisibility(8);
            }
        }
        FragmentHostelNewBinding fragmentHostelNewBinding3 = get_binding();
        TextView textView = fragmentHostelNewBinding3 != null ? fragmentHostelNewBinding3.tvFeeEngnrTotal : null;
        if (textView == null) {
            return;
        }
        textView.setText(String.valueOf(balance));
    }
}