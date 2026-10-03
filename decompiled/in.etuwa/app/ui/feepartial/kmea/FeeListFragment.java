package in.etuwa.app.ui.feepartial.kmea;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.data.model.SuccessResponse;
import in.etuwa.app.data.model.feemedical.FeesMed;
import in.etuwa.app.data.model.feepartial.InstallmentDetails;
import in.etuwa.app.data.model.feepartial.InstallmentDetailsResponse;
import in.etuwa.app.data.model.feepartial.InstallmentListResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.FragmentFeePartialBinding;
import in.etuwa.app.helper.MainCallBackListener;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialogKt;
import in.etuwa.app.ui.leave.student.StudentLeaveAdapter;
import in.etuwa.app.utils.RecycleExtKt;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: FeeListFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class FeeListFragment extends BaseFragment implements FeeListAdapter.CallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentFeePartialBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;

    /* JADX INFO: renamed from: feeListViewModel$delegate, reason: from kotlin metadata */
    private final Lazy feeListViewModel;
    private boolean flag;
    private String installmentId;
    private ArrayList<FeesMed> list;
    private ArrayList<InstallmentDetails> list2;
    private MainCallBackListener listener;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private List<String> selected;
    private List<String> selectedTotal;

    /* JADX INFO: renamed from: spinnerAdapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerAdapter;
    private double total;

    /* JADX INFO: compiled from: FeeListFragment.kt */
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
    public static final FeeListFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public FeeListFragment() {
        final FeeListFragment feeListFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.feepartial.kmea.FeeListFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return feeListFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(feeListFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.feeListViewModel = FragmentViewModelLazyKt.createViewModelLazy(feeListFragment, Reflection.getOrCreateKotlinClass(FeeListViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.feepartial.kmea.FeeListFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.feepartial.kmea.FeeListFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(FeeListViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final FeeListFragment feeListFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<FeeListAdapter>() { // from class: in.etuwa.app.ui.feepartial.kmea.FeeListFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.feepartial.kmea.FeeListAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final FeeListAdapter invoke() {
                ComponentCallbacks componentCallbacks = feeListFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(FeeListAdapter.class), b2, b3);
            }
        });
        this.flag = true;
        this.list = new ArrayList<>();
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.feepartial.kmea.FeeListFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = feeListFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b4, b5);
            }
        });
        final Function0<ParametersHolder> function1 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.feepartial.kmea.FeeListFragment$spinnerAdapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode3 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b6 = 0 == true ? 1 : 0;
        this.spinnerAdapter = LazyKt.lazy(lazyThreadSafetyMode3, (Function0) new Function0<FeePartialSpinnerAdapter>() { // from class: in.etuwa.app.ui.feepartial.kmea.FeeListFragment$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.feepartial.kmea.FeePartialSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final FeePartialSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = feeListFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(FeePartialSpinnerAdapter.class), b6, function1);
            }
        });
        this.selected = new ArrayList();
        this.selectedTotal = new ArrayList();
        this.list2 = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FeeListViewModel getFeeListViewModel() {
        return (FeeListViewModel) this.feeListViewModel.getValue();
    }

    private final FeeListAdapter getAdapter() {
        return (FeeListAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getBinding, reason: from getter */
    public final FragmentFeePartialBinding get_binding() {
        return this._binding;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FeePartialSpinnerAdapter getSpinnerAdapter() {
        return (FeePartialSpinnerAdapter) this.spinnerAdapter.getValue();
    }

    public final List<String> getSelected() {
        return this.selected;
    }

    public final void setSelected(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selected = list;
    }

    public final List<String> getSelectedTotal() {
        return this.selectedTotal;
    }

    public final void setSelectedTotal(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selectedTotal = list;
    }

    public final double getTotal() {
        return this.total;
    }

    public final void setTotal(double d) {
        this.total = d;
    }

    /* JADX INFO: compiled from: FeeListFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/feepartial/kmea/FeeListFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/feepartial/kmea/FeeListFragment;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final FeeListFragment newInstance() {
            return new FeeListFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentFeePartialBinding.inflate(inflater, container, false);
        FragmentFeePartialBinding fragmentFeePartialBinding = get_binding();
        if (fragmentFeePartialBinding != null) {
            fragmentFeePartialBinding.setFeeListViewModel(getFeeListViewModel());
        }
        FragmentFeePartialBinding fragmentFeePartialBinding2 = get_binding();
        if (fragmentFeePartialBinding2 != null) {
            fragmentFeePartialBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentFeePartialBinding fragmentFeePartialBinding3 = get_binding();
        if (fragmentFeePartialBinding3 != null) {
            return fragmentFeePartialBinding3.getRoot();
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
        TextView textView;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle("Fee Pay");
        }
        hideBaseView();
        FragmentFeePartialBinding fragmentFeePartialBinding = get_binding();
        Spinner spinner = fragmentFeePartialBinding != null ? fragmentFeePartialBinding.spinnerInstallment : null;
        if (spinner != null) {
            spinner.setAdapter((SpinnerAdapter) getSpinnerAdapter());
        }
        getPreference().setNewLogin(false);
        FragmentFeePartialBinding fragmentFeePartialBinding2 = get_binding();
        RecyclerView recyclerView = fragmentFeePartialBinding2 != null ? fragmentFeePartialBinding2.rvFee : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        getAdapter().setCallBack(this);
        listenSpinnerResponse();
        getFeeListViewModel().getInstallmentList();
        FragmentFeePartialBinding fragmentFeePartialBinding3 = get_binding();
        Spinner spinner2 = fragmentFeePartialBinding3 != null ? fragmentFeePartialBinding3.spinnerInstallment : null;
        if (spinner2 != null) {
            spinner2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.feepartial.kmea.FeeListFragment.setUp.1
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    FeeListFragment feeListFragment = FeeListFragment.this;
                    feeListFragment.installmentId = feeListFragment.getSpinnerAdapter().getType(position).getId();
                    FeeListFragment.this.getFeeListViewModel().getFees(FeeListFragment.this.getSpinnerAdapter().getType(position).getId());
                }
            });
        }
        listenResponse();
        final HashMap map = new HashMap();
        FragmentFeePartialBinding fragmentFeePartialBinding4 = get_binding();
        if (fragmentFeePartialBinding4 == null || (textView = fragmentFeePartialBinding4.payNowBtn) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.feepartial.kmea.FeeListFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeeListFragment.setUp$lambda$0(this.f$0, map, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$0(FeeListFragment this$0, HashMap FeeCollection, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(FeeCollection, "$FeeCollection");
        this$0.list2.clear();
        this$0.list2.addAll(this$0.getAdapter().getItems());
        HashMap map = FeeCollection;
        map.put("payment", StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
        map.put("batch_id", this$0.getPreference().getBatchId());
        int size = this$0.list2.size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                if (!Intrinsics.areEqual(this$0.list2.get(i).getBalance(), "0.00")) {
                    map.put("FeeCollection[" + this$0.list2.get(i).getFeeheadgroup_id() + "][amount]", this$0.list2.get(i).getEditable_bal());
                    map.put("FeeCollection[" + this$0.list2.get(i).getFeeheadgroup_id() + "][feeheadgroup_id]", this$0.list2.get(i).getFeeheadgroup_id());
                }
                if (i == size) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this$0.getFeeListViewModel().getFeeUrl(map);
        this$0.listenUrlResponse();
    }

    private final void listenResponse() {
        getFeeListViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.feepartial.kmea.FeeListFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FeeListFragment.listenResponse$lambda$2(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$2(FeeListFragment this$0, Resource resource) {
        RecyclerView rvFee;
        RecyclerView rvFee2;
        TextView textView;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i != 1) {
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
            FragmentFeePartialBinding fragmentFeePartialBinding = this$0.get_binding();
            if (fragmentFeePartialBinding == null || (recyclerView = fragmentFeePartialBinding.rvFee) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(recyclerView, message);
            return;
        }
        this$0.hideProgress();
        InstallmentDetailsResponse installmentDetailsResponse = (InstallmentDetailsResponse) resource.getData();
        if (installmentDetailsResponse != null) {
            this$0.showBaseView();
            try {
                if (installmentDetailsResponse.getLogin()) {
                    FeeListAdapter adapter = this$0.getAdapter();
                    ArrayList<InstallmentDetails> installments = installmentDetailsResponse.getInstallments();
                    Context contextRequireContext = this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
                    adapter.addItems(installments, contextRequireContext);
                    this$0.total = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    int size = installmentDetailsResponse.getInstallments().size() - 1;
                    if (size >= 0) {
                        int i2 = 0;
                        while (true) {
                            this$0.total += Double.parseDouble(installmentDetailsResponse.getInstallments().get(i2).getBalance());
                            if (i2 == size) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                    FragmentFeePartialBinding fragmentFeePartialBinding2 = this$0.get_binding();
                    if (fragmentFeePartialBinding2 == null || (textView = fragmentFeePartialBinding2.tvTotal) == null) {
                        return;
                    }
                    textView.setText(String.valueOf(this$0.total));
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                FragmentFeePartialBinding fragmentFeePartialBinding3 = this$0.get_binding();
                if (fragmentFeePartialBinding3 == null || (rvFee2 = fragmentFeePartialBinding3.rvFee) == null) {
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(rvFee2, "rvFee");
                ToastExtKt.showErrorToast(rvFee2, "network error");
                Unit unit2 = Unit.INSTANCE;
            } catch (NullPointerException unused) {
                FragmentFeePartialBinding fragmentFeePartialBinding4 = this$0.get_binding();
                if (fragmentFeePartialBinding4 == null || (rvFee = fragmentFeePartialBinding4.rvFee) == null) {
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(rvFee, "rvFee");
                ToastExtKt.showErrorToast(rvFee, "Some Error occured while loading Fees");
                Unit unit3 = Unit.INSTANCE;
            }
        }
    }

    private final void listenSpinnerResponse() {
        getFeeListViewModel().getInstallmentResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.feepartial.kmea.FeeListFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FeeListFragment.listenSpinnerResponse$lambda$4(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void listenSpinnerResponse$lambda$4(FeeListFragment this$0, Resource resource) {
        RecyclerView rvFee;
        RecyclerView rvFee2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i != 1) {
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
            FragmentFeePartialBinding fragmentFeePartialBinding = this$0.get_binding();
            if (fragmentFeePartialBinding == null || (recyclerView = fragmentFeePartialBinding.rvFee) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(recyclerView, message);
            return;
        }
        this$0.hideProgress();
        InstallmentListResponse installmentListResponse = (InstallmentListResponse) resource.getData();
        if (installmentListResponse != null) {
            this$0.showBaseView();
            try {
                if (installmentListResponse.getLogin()) {
                    this$0.getSpinnerAdapter().addItems(installmentListResponse.getInstallments());
                    this$0 = Unit.INSTANCE;
                } else {
                    FragmentFeePartialBinding fragmentFeePartialBinding2 = this$0.get_binding();
                    if (fragmentFeePartialBinding2 != null && (rvFee2 = fragmentFeePartialBinding2.rvFee) != null) {
                        this$0 = this$0;
                        this$0 = this$0;
                        Intrinsics.checkNotNullExpressionValue(rvFee2, "rvFee");
                        ToastExtKt.showErrorToast(rvFee2, "network error");
                        this$0 = Unit.INSTANCE;
                    }
                }
                this$0 = this$0;
                this$0 = this$0;
                this$0 = this$0;
            } catch (NullPointerException unused) {
                FragmentFeePartialBinding fragmentFeePartialBinding3 = this$0.get_binding();
                if (fragmentFeePartialBinding3 == null || (rvFee = fragmentFeePartialBinding3.rvFee) == null) {
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(rvFee, "rvFee");
                ToastExtKt.showErrorToast(rvFee, "Some Error occured while loading Fees");
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final void listenUrlResponse() {
        getFeeListViewModel().getFeeUrlResponse().observe(getViewLifecycleOwner(), new FeeListFragment$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends SuccessResponse>, Unit>() { // from class: in.etuwa.app.ui.feepartial.kmea.FeeListFragment.listenUrlResponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.feepartial.kmea.FeeListFragment$listenUrlResponse$1$WhenMappings */
            /* JADX INFO: compiled from: FeeListFragment.kt */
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

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Resource<? extends SuccessResponse> resource) {
                invoke2((Resource<SuccessResponse>) resource);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Resource<SuccessResponse> resource) {
                RecyclerView rvFee;
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        FeeListFragment.this.showProgress();
                        return;
                    }
                    if (i == 3) {
                        FeeListFragment.this.hideProgress();
                        FeeListFragment.this.showBaseView();
                        return;
                    } else {
                        if (i != 4) {
                            return;
                        }
                        FeeListFragment.this.hideProgress();
                        FeeListFragment.this.showBaseView();
                        return;
                    }
                }
                FeeListFragment.this.hideProgress();
                SuccessResponse data = resource.getData();
                if (data != null) {
                    FeeListFragment feeListFragment = FeeListFragment.this;
                    feeListFragment.showBaseView();
                    if (data.getSuccess()) {
                        MainCallBackListener mainCallBackListener = feeListFragment.listener;
                        if (mainCallBackListener != null) {
                            mainCallBackListener.openPaymentPage(data.getMessage());
                            return;
                        }
                        return;
                    }
                    FragmentFeePartialBinding fragmentFeePartialBinding = feeListFragment.get_binding();
                    if (fragmentFeePartialBinding == null || (rvFee = fragmentFeePartialBinding.rvFee) == null) {
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(rvFee, "rvFee");
                    ToastExtKt.showErrorToast(rvFee, data.getError());
                }
            }
        }));
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        FragmentFeePartialBinding fragmentFeePartialBinding = get_binding();
        if (fragmentFeePartialBinding == null || (recyclerView = fragmentFeePartialBinding.rvFee) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        FragmentFeePartialBinding fragmentFeePartialBinding = get_binding();
        if (fragmentFeePartialBinding == null || (recyclerView = fragmentFeePartialBinding.rvFee) == null) {
            return;
        }
        RecycleExtKt.hide(recyclerView);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof MainCallBackListener) {
            this.listener = (MainCallBackListener) context;
        } else {
            super.onAttach(context);
        }
    }

    @Override // in.etuwa.app.ui.feepartial.kmea.FeeListAdapter.CallBack
    public void calculateTotal() {
        this.list2.clear();
        this.list2.addAll(getAdapter().getItems());
        this.total = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        int size = this.list2.size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                this.total += Double.parseDouble(this.list2.get(i).getEditable_bal());
                if (i == size) {
                    break;
                } else {
                    i++;
                }
            }
        }
        FragmentFeePartialBinding fragmentFeePartialBinding = get_binding();
        TextView textView = fragmentFeePartialBinding != null ? fragmentFeePartialBinding.tvTotal : null;
        if (textView == null) {
            return;
        }
        textView.setText(String.valueOf(this.total));
    }

    @Override // in.etuwa.app.ui.feepartial.kmea.FeeListAdapter.CallBack
    public void error() {
        RecyclerView recyclerView;
        FragmentFeePartialBinding fragmentFeePartialBinding = get_binding();
        if (fragmentFeePartialBinding == null || (recyclerView = fragmentFeePartialBinding.rvFee) == null) {
            return;
        }
        ToastExtKt.showErrorToast(recyclerView, "Amount must be valid");
    }
}