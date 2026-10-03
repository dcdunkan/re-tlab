package in.etuwa.app.ui.hostelnew.partialpayment;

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
import in.etuwa.app.databinding.FragmentHostelNewPartialBinding;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.ui.hostelnew.HostelNewHistory2Adapter;
import in.etuwa.app.ui.hostelnew.HostelNewHistoryAdapter;
import in.etuwa.app.ui.hostelnew.HostelNewReceiptAdapter;
import in.etuwa.app.ui.hostelnew.confirm.HostelNewConfirmDialog;
import in.etuwa.app.ui.leave.student.StudentLeaveAdapter;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
import java.util.HashMap;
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

/* JADX INFO: compiled from: HostelNewPartialFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HostelNewPartialFragment extends BaseFragment implements HostelNewReceiptAdapter.CallBack, HostelNewConfirmDialog.FeeDetailListner, HostelNewHistoryAdapter.CallBack, HostelNewHistory2Adapter.CallBack, HostelNewPartialMonthlyAdapter.CallBack, HostelNewPartialAdmissionAdapter.CallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentHostelNewPartialBinding _binding;

    /* JADX INFO: renamed from: adapterAdmission$delegate, reason: from kotlin metadata */
    private final Lazy adapterAdmission;

    /* JADX INFO: renamed from: adapterAdmissionHistory$delegate, reason: from kotlin metadata */
    private final Lazy adapterAdmissionHistory;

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

    /* JADX INFO: compiled from: HostelNewPartialFragment.kt */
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
    public static final HostelNewPartialFragment newInstance() {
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

    public HostelNewPartialFragment() {
        final HostelNewPartialFragment hostelNewPartialFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return hostelNewPartialFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(hostelNewPartialFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.hostelNewViewModel = FragmentViewModelLazyKt.createViewModelLazy(hostelNewPartialFragment, Reflection.getOrCreateKotlinClass(HostelNewPartialViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(HostelNewPartialViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final HostelNewPartialFragment hostelNewPartialFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapterMonthly = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<HostelNewPartialMonthlyAdapter>() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialMonthlyAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final HostelNewPartialMonthlyAdapter invoke() {
                ComponentCallbacks componentCallbacks = hostelNewPartialFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(HostelNewPartialMonthlyAdapter.class), b2, b3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.adapterAdmission = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<HostelNewPartialAdmissionAdapter>() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialAdmissionAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final HostelNewPartialAdmissionAdapter invoke() {
                ComponentCallbacks componentCallbacks = hostelNewPartialFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(HostelNewPartialAdmissionAdapter.class), b4, b5);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode3 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b6 = 0 == true ? 1 : 0;
        final byte b7 = 0 == true ? 1 : 0;
        this.adapterReceipt = LazyKt.lazy(lazyThreadSafetyMode3, (Function0) new Function0<HostelNewReceiptAdapter>() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.hostelnew.HostelNewReceiptAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final HostelNewReceiptAdapter invoke() {
                ComponentCallbacks componentCallbacks = hostelNewPartialFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(HostelNewReceiptAdapter.class), b6, b7);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode4 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b8 = 0 == true ? 1 : 0;
        final byte b9 = 0 == true ? 1 : 0;
        this.adapterAdmissionHistory = LazyKt.lazy(lazyThreadSafetyMode4, (Function0) new Function0<HostelNewHistoryAdapter>() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$special$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.hostelnew.HostelNewHistoryAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final HostelNewHistoryAdapter invoke() {
                ComponentCallbacks componentCallbacks = hostelNewPartialFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(HostelNewHistoryAdapter.class), b8, b9);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode5 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b10 = 0 == true ? 1 : 0;
        final byte b11 = 0 == true ? 1 : 0;
        this.adapterMonthlyHistory = LazyKt.lazy(lazyThreadSafetyMode5, (Function0) new Function0<HostelNewHistory2Adapter>() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$special$$inlined$inject$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.hostelnew.HostelNewHistory2Adapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final HostelNewHistory2Adapter invoke() {
                ComponentCallbacks componentCallbacks = hostelNewPartialFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(HostelNewHistory2Adapter.class), b10, b11);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode6 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b12 = 0 == true ? 1 : 0;
        final byte b13 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode6, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$special$$inlined$inject$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = hostelNewPartialFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b12, b13);
            }
        });
        this.hostelAdmission = new ArrayList<>();
        this.hostelMonthly = new ArrayList<>();
        this.status = false;
    }

    private final HostelNewPartialViewModel getHostelNewViewModel() {
        return (HostelNewPartialViewModel) this.hostelNewViewModel.getValue();
    }

    private final HostelNewPartialMonthlyAdapter getAdapterMonthly() {
        return (HostelNewPartialMonthlyAdapter) this.adapterMonthly.getValue();
    }

    private final HostelNewPartialAdmissionAdapter getAdapterAdmission() {
        return (HostelNewPartialAdmissionAdapter) this.adapterAdmission.getValue();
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
    private final FragmentHostelNewPartialBinding get_binding() {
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

    /* JADX INFO: compiled from: HostelNewPartialFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/hostelnew/partialpayment/HostelNewPartialFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/hostelnew/partialpayment/HostelNewPartialFragment;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final HostelNewPartialFragment newInstance() {
            return new HostelNewPartialFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentHostelNewPartialBinding.inflate(inflater, container, false);
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding = get_binding();
        if (fragmentHostelNewPartialBinding != null) {
            fragmentHostelNewPartialBinding.setHostelNewViewModel(getHostelNewViewModel());
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding2 = get_binding();
        if (fragmentHostelNewPartialBinding2 != null) {
            fragmentHostelNewPartialBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding3 = get_binding();
        if (fragmentHostelNewPartialBinding3 != null) {
            return fragmentHostelNewPartialBinding3.getRoot();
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
        MaterialButton materialButton;
        MaterialButton materialButton2;
        MaterialButton materialButton3;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle("Hostel Fee");
        }
        hideBaseView();
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding = get_binding();
        RecyclerView recyclerView = fragmentHostelNewPartialBinding != null ? fragmentHostelNewPartialBinding.rvMonthly : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapterMonthly());
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding2 = get_binding();
        RecyclerView recyclerView2 = fragmentHostelNewPartialBinding2 != null ? fragmentHostelNewPartialBinding2.rvAdmission : null;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(getAdapterAdmission());
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding3 = get_binding();
        RecyclerView recyclerView3 = fragmentHostelNewPartialBinding3 != null ? fragmentHostelNewPartialBinding3.rvReceipts : null;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(getAdapterReceipt());
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding4 = get_binding();
        RecyclerView recyclerView4 = fragmentHostelNewPartialBinding4 != null ? fragmentHostelNewPartialBinding4.rvAdmissionHistory : null;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(getAdapterAdmissionHistory());
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding5 = get_binding();
        RecyclerView recyclerView5 = fragmentHostelNewPartialBinding5 != null ? fragmentHostelNewPartialBinding5.rvMonthlyHistory : null;
        if (recyclerView5 != null) {
            recyclerView5.setAdapter(getAdapterMonthlyHistory());
        }
        getAdapterMonthly().setCallBack(this);
        getAdapterAdmission().setCallBack(this);
        getPreference().setNewLogin(false);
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
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding6 = get_binding();
        if (fragmentHostelNewPartialBinding6 != null && (materialButton3 = fragmentHostelNewPartialBinding6.payOnlineBtn) != null) {
            materialButton3.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HostelNewPartialFragment.setUp$lambda$0(this.f$0, view);
                }
            });
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding7 = get_binding();
        if (fragmentHostelNewPartialBinding7 != null && (materialButton2 = fragmentHostelNewPartialBinding7.receiptBtn) != null) {
            materialButton2.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HostelNewPartialFragment.setUp$lambda$1(this.f$0, view);
                }
            });
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding8 = get_binding();
        if (fragmentHostelNewPartialBinding8 == null || (materialButton = fragmentHostelNewPartialBinding8.payFeeEngnrBtn) == null) {
            return;
        }
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HostelNewPartialFragment.setUp$lambda$2(map2, map, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$0(HostelNewPartialFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding = this$0.get_binding();
        MaterialButton materialButton = fragmentHostelNewPartialBinding != null ? fragmentHostelNewPartialBinding.payOnlineBtn : null;
        if (materialButton != null) {
            materialButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#4CAF50")));
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding2 = this$0.get_binding();
        MaterialButton materialButton2 = fragmentHostelNewPartialBinding2 != null ? fragmentHostelNewPartialBinding2.receiptBtn : null;
        if (materialButton2 != null) {
            materialButton2.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#2077C9")));
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding3 = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout = fragmentHostelNewPartialBinding3 != null ? fragmentHostelNewPartialBinding3.swipeLayout : null;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setVisibility(0);
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding4 = this$0.get_binding();
        MaterialCardView materialCardView = fragmentHostelNewPartialBinding4 != null ? fragmentHostelNewPartialBinding4.payBtnLyt : null;
        if (materialCardView != null) {
            materialCardView.setVisibility(0);
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding5 = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout2 = fragmentHostelNewPartialBinding5 != null ? fragmentHostelNewPartialBinding5.swipeLayoutHistory : null;
        if (swipeRefreshLayout2 == null) {
            return;
        }
        swipeRefreshLayout2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(HostelNewPartialFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding = this$0.get_binding();
        MaterialButton materialButton = fragmentHostelNewPartialBinding != null ? fragmentHostelNewPartialBinding.payOnlineBtn : null;
        if (materialButton != null) {
            materialButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#2077C9")));
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding2 = this$0.get_binding();
        MaterialButton materialButton2 = fragmentHostelNewPartialBinding2 != null ? fragmentHostelNewPartialBinding2.receiptBtn : null;
        if (materialButton2 != null) {
            materialButton2.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#4CAF50")));
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding3 = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout = fragmentHostelNewPartialBinding3 != null ? fragmentHostelNewPartialBinding3.swipeLayout : null;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setVisibility(8);
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding4 = this$0.get_binding();
        MaterialCardView materialCardView = fragmentHostelNewPartialBinding4 != null ? fragmentHostelNewPartialBinding4.payBtnLyt : null;
        if (materialCardView != null) {
            materialCardView.setVisibility(8);
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding5 = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout2 = fragmentHostelNewPartialBinding5 != null ? fragmentHostelNewPartialBinding5.swipeLayoutHistory : null;
        if (swipeRefreshLayout2 == null) {
            return;
        }
        swipeRefreshLayout2.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$2(HashMap map, HashMap feeCollection, HostelNewPartialFragment hostelNewPartialFragment, View view) {
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Object obj;
        String str9;
        String str10;
        Object obj2;
        String str11;
        String str12;
        int i2;
        String str13;
        String str14;
        String str15;
        String str16;
        Object obj3;
        String str17;
        HostelNewPartialFragment hostelNewPartialFragment2;
        Object obj4;
        int i3;
        String str18;
        String str19;
        HashMap feeReceipt = map;
        HostelNewPartialFragment this$0 = hostelNewPartialFragment;
        Intrinsics.checkNotNullParameter(feeReceipt, "$feeReceipt");
        Intrinsics.checkNotNullParameter(feeCollection, "$feeCollection");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        map.clear();
        feeCollection.clear();
        this$0.hostelAdmission = hostelNewPartialFragment.getAdapterAdmission().getItems();
        this$0.hostelMonthly = hostelNewPartialFragment.getAdapterMonthly().getItems();
        int size = this$0.hostelAdmission.size();
        double balance = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        for (int i4 = 0; i4 < size; i4++) {
            if (this$0.hostelAdmission.get(i4).is_selected()) {
                balance += this$0.hostelAdmission.get(i4).getBalance();
            }
        }
        int size2 = this$0.hostelMonthly.size();
        int fine = 0;
        for (int i5 = 0; i5 < size2; i5++) {
            if (this$0.hostelMonthly.get(i5).is_selected()) {
                balance += (double) this$0.hostelMonthly.get(i5).getBalance();
                fine += this$0.hostelMonthly.get(i5).getFine();
            }
        }
        int size3 = this$0.hostelAdmission.size();
        int i6 = 0;
        while (true) {
            i = fine;
            str = "Sub Total";
            str2 = "Fine";
            str3 = "HostelFeeReceipt[amount]";
            str4 = "HostelFeeReceipt[fine_amount]";
            str5 = "4";
            str6 = "][amount]";
            str7 = "payment";
            str8 = StudentLeaveAdapter.LEAVE_TYPE_ADVANCE;
            obj = "Total";
            str9 = "HostelFeeCollection[";
            if (i6 >= size3) {
                break;
            }
            int i7 = size3;
            if (this$0.hostelAdmission.get(i6).is_selected()) {
                ArrayList<HostelFee> payment = this$0.hostelAdmission.get(i6).getPayment();
                int size4 = payment.size();
                String str20 = "][";
                HashMap map2 = feeReceipt;
                map2.put("payment", StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
                map2.put("fee_group_type", StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
                map2.put("Transaction[method]", "4");
                double amount = ((double) ((int) payment.get(i6).getAmount())) - (payment.get(i6).getPayable() + ((double) payment.get(i6).getPaid()));
                map2.put("HostelFeeReceipt[fine_amount]", String.valueOf(amount));
                map2.put("HostelFeeReceipt[total_amount]", String.valueOf(amount + balance));
                map2.put("HostelFeeReceipt[amount]", String.valueOf(balance));
                map2.put("fine_8", "0");
                int i8 = 0;
                while (i8 < size4) {
                    if (Intrinsics.areEqual(payment.get(i8).getName(), "Fine") || Intrinsics.areEqual(payment.get(i8).getName(), "Sub Total")) {
                        obj4 = obj;
                    } else {
                        obj4 = obj;
                        if (!Intrinsics.areEqual(payment.get(i8).getName(), obj4)) {
                            HashMap map3 = feeCollection;
                            int installment = payment.get(i8).getInstallment();
                            String feegroup_id = payment.get(i8).getFeegroup_id();
                            String feehead_id = payment.get(i8).getFeehead_id();
                            str18 = str9;
                            StringBuilder sb = new StringBuilder(str18);
                            sb.append(installment);
                            str19 = str20;
                            sb.append(str19);
                            sb.append(feegroup_id);
                            sb.append(str19);
                            sb.append(feehead_id);
                            String str21 = str6;
                            sb.append(str21);
                            map3.put(sb.toString(), String.valueOf(payment.get(i8).getBalance()));
                            int i9 = size4;
                            str6 = str21;
                            map3.put(str18 + payment.get(i8).getInstallment() + str19 + payment.get(i8).getFeegroup_id() + str19 + payment.get(i8).getFeehead_id() + "][feegroup_id]", payment.get(i8).getFeegroup_id());
                            map3.put(str18 + payment.get(i8).getInstallment() + str19 + payment.get(i8).getFeegroup_id() + str19 + payment.get(i8).getFeehead_id() + "][feehead_id]", payment.get(i8).getFeehead_id());
                            map3.put(str18 + payment.get(i8).getInstallment() + str19 + payment.get(i8).getFeegroup_id() + str19 + payment.get(i8).getFeehead_id() + "][tenant_id]", payment.get(i8).getTenant_id());
                            map3.put(str18 + payment.get(i8).getInstallment() + str19 + payment.get(i8).getFeegroup_id() + str19 + payment.get(i8).getFeehead_id() + "][installment]", String.valueOf(payment.get(i8).getInstallment()));
                            map3.put(str18 + payment.get(i8).getInstallment() + str19 + payment.get(i8).getFeegroup_id() + str19 + payment.get(i8).getFeehead_id() + "][user_id]", payment.get(i8).getUser_id());
                            map3.put(str18 + payment.get(i8).getInstallment() + str19 + payment.get(i8).getFeegroup_id() + str19 + payment.get(i8).getFeehead_id() + "][status]", String.valueOf(payment.get(i8).getStatus()));
                            map3.put(str18 + payment.get(i8).getInstallment() + str19 + payment.get(i8).getFeegroup_id() + str19 + payment.get(i8).getFeehead_id() + "][hostel_id]", payment.get(i8).getHostel_id());
                            map3.put(str18 + payment.get(i8).getInstallment() + str19 + payment.get(i8).getFeegroup_id() + str19 + payment.get(i8).getFeehead_id() + "][month]", hostelNewPartialFragment.hostelAdmission.get(i6).getM());
                            i3 = i9;
                            map3.put(str18 + payment.get(i8).getInstallment() + str19 + payment.get(i8).getFeegroup_id() + str19 + payment.get(i8).getFeehead_id() + "][year]", hostelNewPartialFragment.hostelAdmission.get(i6).getY());
                            map3.put(str18 + payment.get(i8).getInstallment() + str19 + payment.get(i8).getFeegroup_id() + str19 + payment.get(i8).getFeehead_id() + "][feeheadgroup_id]", payment.get(i8).getFeeheadgroup_id());
                            map3.put(str18 + payment.get(i8).getInstallment() + str19 + payment.get(i8).getFeegroup_id() + str19 + payment.get(i8).getFeehead_id() + "][scholarship_amount]", String.valueOf(payment.get(i8).getAdjustment()));
                        }
                        i8++;
                        obj = obj4;
                        str20 = str19;
                        size4 = i3;
                        str9 = str18;
                    }
                    str18 = str9;
                    str19 = str20;
                    i3 = size4;
                    i8++;
                    obj = obj4;
                    str20 = str19;
                    size4 = i3;
                    str9 = str18;
                }
                hostelNewPartialFragment2 = hostelNewPartialFragment;
            } else {
                hostelNewPartialFragment2 = this$0;
            }
            i6++;
            feeReceipt = map;
            this$0 = hostelNewPartialFragment2;
            fine = i;
            size3 = i7;
        }
        HostelNewPartialFragment hostelNewPartialFragment3 = this$0;
        Object obj5 = obj;
        String str22 = str9;
        int size5 = hostelNewPartialFragment3.hostelMonthly.size();
        String str23 = "][";
        int i10 = 0;
        while (i10 < size5) {
            int i11 = size5;
            if (hostelNewPartialFragment3.hostelMonthly.get(i10).is_selected()) {
                ArrayList<HostelFee> payment2 = hostelNewPartialFragment3.hostelMonthly.get(i10).getPayment();
                String str24 = str22;
                int size6 = payment2.size();
                Object obj6 = obj5;
                str11 = str;
                HashMap map4 = map;
                map4.put(str7, str8);
                map4.put("Transaction[method]", str5);
                map4.put(str4, String.valueOf(i));
                int i12 = i;
                map4.put("HostelFeeReceipt[total_amount]", String.valueOf(((double) i12) + balance));
                map4.put(str3, String.valueOf(balance));
                i2 = i12;
                map4.put("fine_" + hostelNewPartialFragment3.hostelMonthly.get(i10).getYear() + HelpFormatter.DEFAULT_OPT_PREFIX + hostelNewPartialFragment3.hostelMonthly.get(i10).getMonth() + "-01", String.valueOf(hostelNewPartialFragment3.hostelMonthly.get(i10).getFine()));
                int i13 = 0;
                while (i13 < size6) {
                    if (!Intrinsics.areEqual(payment2.get(i13).getName(), str2)) {
                        String str25 = str11;
                        if (Intrinsics.areEqual(payment2.get(i13).getName(), str25)) {
                            str11 = str25;
                        } else {
                            Object obj7 = obj6;
                            if (Intrinsics.areEqual(payment2.get(i13).getName(), obj7)) {
                                str11 = str25;
                                obj3 = obj7;
                                str17 = str6;
                            } else {
                                HashMap map5 = feeCollection;
                                int installment2 = payment2.get(i13).getInstallment();
                                size6 = size6;
                                String year = hostelNewPartialFragment3.hostelMonthly.get(i10).getYear();
                                str11 = str25;
                                String month = hostelNewPartialFragment3.hostelMonthly.get(i10).getMonth();
                                str7 = str7;
                                String feehead_id2 = payment2.get(i13).getFeehead_id();
                                obj3 = obj7;
                                str2 = str2;
                                str24 = str24;
                                StringBuilder sb2 = new StringBuilder(str24);
                                sb2.append(installment2);
                                str23 = str23;
                                sb2.append(str23);
                                sb2.append(year);
                                sb2.append(str23);
                                sb2.append(month);
                                sb2.append(str23);
                                sb2.append(feehead_id2);
                                String str26 = str6;
                                sb2.append(str26);
                                map5.put(sb2.toString(), String.valueOf(payment2.get(i13).getBalance()));
                                str17 = str26;
                                map5.put(str24 + payment2.get(i13).getInstallment() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getYear() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getMonth() + str23 + payment2.get(i13).getFeehead_id() + "][feegroup_id]", payment2.get(i13).getFeegroup_id());
                                map5.put(str24 + payment2.get(i13).getInstallment() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getYear() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getMonth() + str23 + payment2.get(i13).getFeehead_id() + "][feehead_id]", payment2.get(i13).getFeehead_id());
                                map5.put(str24 + payment2.get(i13).getInstallment() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getYear() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getMonth() + str23 + payment2.get(i13).getFeehead_id() + "][feeheadgroup_id]", payment2.get(i13).getFeeheadgroup_id());
                                map5.put(str24 + payment2.get(i13).getInstallment() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getYear() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getMonth() + str23 + payment2.get(i13).getFeehead_id() + "][tenant_id]", payment2.get(i13).getTenant_id());
                                map5.put(str24 + payment2.get(i13).getInstallment() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getYear() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getMonth() + str23 + payment2.get(i13).getFeehead_id() + "][installment]", String.valueOf(payment2.get(i13).getInstallment()));
                                map5.put(str24 + payment2.get(i13).getInstallment() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getYear() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getMonth() + str23 + payment2.get(i13).getFeehead_id() + "][user_id]", payment2.get(i13).getUser_id());
                                map5.put(str24 + payment2.get(i13).getInstallment() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getYear() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getMonth() + str23 + payment2.get(i13).getFeehead_id() + "][status]", String.valueOf(payment2.get(i13).getStatus()));
                                map5.put(str24 + payment2.get(i13).getInstallment() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getYear() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getMonth() + str23 + payment2.get(i13).getFeehead_id() + "][hostel_id]", payment2.get(i13).getHostel_id());
                                map5.put(str24 + payment2.get(i13).getInstallment() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getYear() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getMonth() + str23 + payment2.get(i13).getFeehead_id() + "][month]", hostelNewPartialFragment3.hostelMonthly.get(i10).getMonth());
                                map5.put(str24 + payment2.get(i13).getInstallment() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getYear() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getMonth() + str23 + payment2.get(i13).getFeehead_id() + "][year]", hostelNewPartialFragment3.hostelMonthly.get(i10).getYear());
                                map5.put(str24 + payment2.get(i13).getInstallment() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getYear() + str23 + hostelNewPartialFragment3.hostelMonthly.get(i10).getMonth() + str23 + payment2.get(i13).getFeehead_id() + "][scholarship_amount]", String.valueOf(payment2.get(i13).getAdjustment()));
                            }
                        }
                        i13++;
                        str23 = str23;
                        str3 = str3;
                        str6 = str17;
                        size6 = size6;
                        obj6 = obj3;
                        str7 = str7;
                        str24 = str24;
                        str2 = str2;
                    }
                    obj3 = obj6;
                    str17 = str6;
                    i13++;
                    str23 = str23;
                    str3 = str3;
                    str6 = str17;
                    size6 = size6;
                    obj6 = obj3;
                    str7 = str7;
                    str24 = str24;
                    str2 = str2;
                }
                str10 = str7;
                str12 = str2;
                str14 = str24;
                obj2 = obj6;
                str16 = str23;
                str13 = str6;
                str15 = str3;
            } else {
                str10 = str7;
                obj2 = obj5;
                str11 = str;
                str12 = str2;
                i2 = i;
                str13 = str6;
                str14 = str22;
                str15 = str3;
                str16 = str23;
            }
            i10++;
            str22 = str14;
            str23 = str16;
            str5 = str5;
            str3 = str15;
            size5 = i11;
            str6 = str13;
            str = str11;
            str8 = str8;
            str4 = str4;
            i = i2;
            balance = balance;
            obj5 = obj2;
            str7 = str10;
            str2 = str12;
        }
        System.out.println(map);
        System.out.println(feeCollection);
        hostelNewPartialFragment.getHostelNewViewModel().getHostelPay(feeCollection, map);
    }

    private final void listenAdmissionResponse() {
        getHostelNewViewModel().getAdmissionResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HostelNewPartialFragment.listenAdmissionResponse$lambda$4(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenAdmissionResponse$lambda$4(HostelNewPartialFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            HostelNewAdmissionResponse hostelNewAdmissionResponse = (HostelNewAdmissionResponse) resource.getData();
            if (hostelNewAdmissionResponse != null) {
                this$0.showBaseView();
                try {
                    HostelNewPartialAdmissionAdapter adapterAdmission = this$0.getAdapterAdmission();
                    ArrayList<HostelNewAdmission> hostel = hostelNewAdmissionResponse.getHostel();
                    Boolean bool = this$0.status;
                    adapterAdmission.addAdmsnItems(hostel, bool != null ? bool.booleanValue() : false);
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
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding = this$0.get_binding();
        if (fragmentHostelNewPartialBinding == null || (recyclerView = fragmentHostelNewPartialBinding.rvMonthly) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    private final void listenMonthlyResponse() {
        getHostelNewViewModel().getMonthlyResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HostelNewPartialFragment.listenMonthlyResponse$lambda$6(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenMonthlyResponse$lambda$6(HostelNewPartialFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            HostelNewMonthlyResponse hostelNewMonthlyResponse = (HostelNewMonthlyResponse) resource.getData();
            if (hostelNewMonthlyResponse != null) {
                this$0.showBaseView();
                HostelNewPartialMonthlyAdapter adapterMonthly = this$0.getAdapterMonthly();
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
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding = this$0.get_binding();
        if (fragmentHostelNewPartialBinding == null || (recyclerView = fragmentHostelNewPartialBinding.rvMonthly) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    private final void listenHistoryResponse() {
        getHostelNewViewModel().getHistoryResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HostelNewPartialFragment.listenHistoryResponse$lambda$8(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenHistoryResponse$lambda$8(HostelNewPartialFragment this$0, Resource resource) {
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
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding = this$0.get_binding();
        if (fragmentHostelNewPartialBinding == null || (recyclerView = fragmentHostelNewPartialBinding.rvMonthly) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    private final void listenPayResponse() {
        getHostelNewViewModel().getHostelPayResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HostelNewPartialFragment.listenPayResponse$lambda$10(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenPayResponse$lambda$10(HostelNewPartialFragment this$0, Resource resource) {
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
                hostelNewConfirmDialogNewInstance.setCallBack2(this$0);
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
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding = this$0.get_binding();
        if (fragmentHostelNewPartialBinding == null || (recyclerView = fragmentHostelNewPartialBinding.rvMonthly) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    private final void listenStatusResponse() {
        getHostelNewViewModel().getStatusResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HostelNewPartialFragment.listenStatusResponse$lambda$12(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenStatusResponse$lambda$12(HostelNewPartialFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            HostelStatusNew hostelStatusNew = (HostelStatusNew) resource.getData();
            if (hostelStatusNew != null) {
                this$0.showBaseView();
                this$0.status = Boolean.valueOf(hostelStatusNew.getAllpayment());
                FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding = this$0.get_binding();
                TextView textView = fragmentHostelNewPartialBinding != null ? fragmentHostelNewPartialBinding.tvFeeEngnrTotal : null;
                if (textView != null) {
                    textView.setText(IdManager.DEFAULT_VERSION_NAME);
                }
                FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding2 = this$0.get_binding();
                MaterialButton materialButton = fragmentHostelNewPartialBinding2 != null ? fragmentHostelNewPartialBinding2.payFeeEngnrBtn : null;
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
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding3 = this$0.get_binding();
        if (fragmentHostelNewPartialBinding3 == null || (recyclerView = fragmentHostelNewPartialBinding3.rvMonthly) == null) {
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

    @Override // in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialAdmissionAdapter.CallBack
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
            FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding = get_binding();
            MaterialButton materialButton = fragmentHostelNewPartialBinding != null ? fragmentHostelNewPartialBinding.payFeeEngnrBtn : null;
            if (materialButton != null) {
                materialButton.setVisibility(0);
            }
        } else {
            FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding2 = get_binding();
            MaterialButton materialButton2 = fragmentHostelNewPartialBinding2 != null ? fragmentHostelNewPartialBinding2.payFeeEngnrBtn : null;
            if (materialButton2 != null) {
                materialButton2.setVisibility(8);
            }
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding3 = get_binding();
        TextView textView = fragmentHostelNewPartialBinding3 != null ? fragmentHostelNewPartialBinding3.tvFeeEngnrTotal : null;
        if (textView == null) {
            return;
        }
        textView.setText(String.valueOf(balance));
    }

    @Override // in.etuwa.app.ui.hostelnew.partialpayment.HostelNewPartialMonthlyAdapter.CallBack
    public void feeClickedMonthly() {
        Boolean bool = this.status;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            getAdapterAdmission().unCheckFees();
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
            FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding = get_binding();
            MaterialButton materialButton = fragmentHostelNewPartialBinding != null ? fragmentHostelNewPartialBinding.payFeeEngnrBtn : null;
            if (materialButton != null) {
                materialButton.setVisibility(0);
            }
        } else {
            FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding2 = get_binding();
            MaterialButton materialButton2 = fragmentHostelNewPartialBinding2 != null ? fragmentHostelNewPartialBinding2.payFeeEngnrBtn : null;
            if (materialButton2 != null) {
                materialButton2.setVisibility(8);
            }
        }
        FragmentHostelNewPartialBinding fragmentHostelNewPartialBinding3 = get_binding();
        TextView textView = fragmentHostelNewPartialBinding3 != null ? fragmentHostelNewPartialBinding3.tvFeeEngnrTotal : null;
        if (textView == null) {
            return;
        }
        textView.setText(String.valueOf(balance));
    }
}