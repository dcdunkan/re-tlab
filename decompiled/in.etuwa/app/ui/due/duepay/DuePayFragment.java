package in.etuwa.app.ui.due.duepay;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.due.duepay.DuePayUrl;
import in.etuwa.app.data.model.due.duepaynew.DuePayNew;
import in.etuwa.app.data.model.due.duepaynew.DuePayNewResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.DuePayFragmentBinding;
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
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: DuePayFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class DuePayFragment extends BaseFragment implements DuePayAdapter.CallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private DuePayFragmentBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;

    /* JADX INFO: renamed from: duePayViewModel$delegate, reason: from kotlin metadata */
    private final Lazy duePayViewModel;
    private ArrayList<DuePayNew> list;
    private MainCallBackListener listener;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private List<String> selected;
    private double total;

    /* JADX INFO: compiled from: DuePayFragment.kt */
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
    public static final DuePayFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public DuePayFragment() {
        final DuePayFragment duePayFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.due.duepay.DuePayFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return duePayFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(duePayFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.duePayViewModel = FragmentViewModelLazyKt.createViewModelLazy(duePayFragment, Reflection.getOrCreateKotlinClass(DuePayViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.due.duepay.DuePayFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.due.duepay.DuePayFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(DuePayViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final DuePayFragment duePayFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<DuePayAdapter>() { // from class: in.etuwa.app.ui.due.duepay.DuePayFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.due.duepay.DuePayAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final DuePayAdapter invoke() {
                ComponentCallbacks componentCallbacks = duePayFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(DuePayAdapter.class), b2, b3);
            }
        });
        this.selected = new ArrayList();
        this.list = new ArrayList<>();
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.due.duepay.DuePayFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = duePayFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b4, b5);
            }
        });
    }

    private final DuePayViewModel getDuePayViewModel() {
        return (DuePayViewModel) this.duePayViewModel.getValue();
    }

    private final DuePayAdapter getAdapter() {
        return (DuePayAdapter) this.adapter.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final DuePayFragmentBinding get_binding() {
        return this._binding;
    }

    public final List<String> getSelected() {
        return this.selected;
    }

    public final void setSelected(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selected = list;
    }

    public final double getTotal() {
        return this.total;
    }

    public final void setTotal(double d) {
        this.total = d;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    /* JADX INFO: compiled from: DuePayFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/due/duepay/DuePayFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/due/duepay/DuePayFragment;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final DuePayFragment newInstance() {
            return new DuePayFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DuePayFragmentBinding.inflate(inflater, container, false);
        DuePayFragmentBinding duePayFragmentBinding = get_binding();
        if (duePayFragmentBinding != null) {
            duePayFragmentBinding.setDuePayViewModel(getDuePayViewModel());
        }
        DuePayFragmentBinding duePayFragmentBinding2 = get_binding();
        if (duePayFragmentBinding2 != null) {
            duePayFragmentBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        DuePayFragmentBinding duePayFragmentBinding3 = get_binding();
        if (duePayFragmentBinding3 != null) {
            return duePayFragmentBinding3.getRoot();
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
        SwipeRefreshLayout swipeRefreshLayout;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle(getString(R.string.due));
        }
        hideBaseView();
        DuePayFragmentBinding duePayFragmentBinding = get_binding();
        RecyclerView recyclerView = duePayFragmentBinding != null ? duePayFragmentBinding.rvDuePay : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        getAdapter().setCallBack(this);
        listenResponse();
        final HashMap map = new HashMap();
        final HashMap map2 = new HashMap();
        DuePayFragmentBinding duePayFragmentBinding2 = get_binding();
        if (duePayFragmentBinding2 != null && (swipeRefreshLayout = duePayFragmentBinding2.swipeLayout) != null) {
            swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: in.etuwa.app.ui.due.duepay.DuePayFragment$$ExternalSyntheticLambda0
                @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    DuePayFragment.setUp$lambda$0(this.f$0);
                }
            });
        }
        DuePayFragmentBinding duePayFragmentBinding3 = get_binding();
        if (duePayFragmentBinding3 == null || (textView = duePayFragmentBinding3.payDueBtn) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.due.duepay.DuePayFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DuePayFragment.setUp$lambda$1(map2, this, map, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$0(DuePayFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getDuePayViewModel().getDues();
        DuePayFragmentBinding duePayFragmentBinding = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout = duePayFragmentBinding != null ? duePayFragmentBinding.swipeLayout : null;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(HashMap dueFeeReceipt, DuePayFragment this$0, HashMap dueFeeCollection, View view) {
        Intrinsics.checkNotNullParameter(dueFeeReceipt, "$dueFeeReceipt");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(dueFeeCollection, "$dueFeeCollection");
        HashMap map = dueFeeReceipt;
        map.put("DueFeeReceipt[amount]", String.valueOf(this$0.total));
        int i = 0;
        map.put("DueFeeReceipt[receipt_date]", this$0.list.get(0).getDate());
        map.put("Transaction[method]", "5");
        map.put("payment", StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
        map.put("admission_no", this$0.list.get(0).getAdmission_no());
        map.put("batch_id", this$0.getPreference().getBatchId());
        int size = this$0.selected.size() - 1;
        if (size >= 0) {
            while (true) {
                if (Intrinsics.areEqual(this$0.selected.get(i), "true")) {
                    HashMap map2 = dueFeeCollection;
                    map2.put("DueFeeCollection[" + this$0.list.get(i).getStudent_id() + "][" + this$0.list.get(i).getDue_id() + "][" + this$0.list.get(i).getHead_id() + "][amount]", this$0.list.get(i).getBalance());
                    map2.put("DueFeeCollection[" + this$0.list.get(i).getStudent_id() + "][" + this$0.list.get(i).getDue_id() + "][" + this$0.list.get(i).getHead_id() + "][student_id]", this$0.list.get(i).getStudent_id());
                    map2.put("DueFeeCollection[" + this$0.list.get(i).getStudent_id() + "][" + this$0.list.get(i).getDue_id() + "][" + this$0.list.get(i).getHead_id() + "][head_id]", this$0.list.get(i).getHead_id());
                    map2.put("DueFeeCollection[" + this$0.list.get(i).getStudent_id() + "][" + this$0.list.get(i).getDue_id() + "][" + this$0.list.get(i).getHead_id() + "][due_id]", this$0.list.get(i).getDue_id());
                    map2.put("DueFeeCollection[" + this$0.list.get(i).getStudent_id() + "][" + this$0.list.get(i).getDue_id() + "][" + this$0.list.get(i).getHead_id() + "][batch_id]", this$0.getPreference().getBatchId());
                    map2.put("DueFeeCollection[" + this$0.list.get(i).getStudent_id() + "][" + this$0.list.get(i).getDue_id() + "][" + this$0.list.get(i).getHead_id() + "][semester_id]", this$0.getPreference().getUserSemId());
                    map2.put("DueFeeCollection[" + this$0.list.get(i).getStudent_id() + "][" + this$0.list.get(i).getDue_id() + "][" + this$0.list.get(i).getHead_id() + "][dept_id]", this$0.list.get(i).getDepartment_id());
                    map2.put("DueFeeCollection[" + this$0.list.get(i).getStudent_id() + "][" + this$0.list.get(i).getDue_id() + "][" + this$0.list.get(i).getHead_id() + "][collection_date]", this$0.list.get(i).getDate());
                    map2.put("DueFeeCollection[" + this$0.list.get(i).getStudent_id() + "][" + this$0.list.get(i).getDue_id() + "][" + this$0.list.get(i).getHead_id() + "][status]", StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
                    map2.put("DueFeeCollection[" + this$0.list.get(i).getStudent_id() + "][" + this$0.list.get(i).getDue_id() + "][" + this$0.list.get(i).getHead_id() + "][year_id]", this$0.list.get(i).getYear_id());
                }
                if (i == size) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this$0.getDuePayViewModel().getDueUrl(dueFeeCollection, map);
        this$0.listenUrlResponse();
        System.out.println(this$0.selected);
        System.out.println(this$0.total);
        System.out.println(dueFeeCollection);
    }

    private final void listenResponse() {
        getDuePayViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.due.duepay.DuePayFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DuePayFragment.listenResponse$lambda$3(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$3(DuePayFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            DuePayNewResponse duePayNewResponse = (DuePayNewResponse) resource.getData();
            if (duePayNewResponse != null) {
                this$0.showBaseView();
                try {
                    this$0.list = duePayNewResponse.getCollect();
                    DuePayAdapter adapter = this$0.getAdapter();
                    ArrayList<DuePayNew> collect = duePayNewResponse.getCollect();
                    Context contextRequireContext = this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
                    adapter.addItems(collect, contextRequireContext);
                    return;
                } catch (NullPointerException unused) {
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
        DuePayFragmentBinding duePayFragmentBinding = this$0.get_binding();
        if (duePayFragmentBinding == null || (recyclerView = duePayFragmentBinding.rvDuePay) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    private final void listenUrlResponse() {
        getDuePayViewModel().getDueUrlResponse().observe(getViewLifecycleOwner(), new DuePayFragment$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends DuePayUrl>, Unit>() { // from class: in.etuwa.app.ui.due.duepay.DuePayFragment.listenUrlResponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.due.duepay.DuePayFragment$listenUrlResponse$1$WhenMappings */
            /* JADX INFO: compiled from: DuePayFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Resource<? extends DuePayUrl> resource) {
                invoke2((Resource<DuePayUrl>) resource);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Resource<DuePayUrl> resource) {
                MainCallBackListener mainCallBackListener;
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        DuePayFragment.this.showProgress();
                        return;
                    }
                    if (i == 3) {
                        DuePayFragment.this.hideProgress();
                        DuePayFragment.this.showBaseView();
                        return;
                    } else {
                        if (i != 4) {
                            return;
                        }
                        DuePayFragment.this.hideProgress();
                        DuePayFragment.this.showBaseView();
                        return;
                    }
                }
                DuePayFragment.this.hideProgress();
                DuePayUrl data = resource.getData();
                if (data != null) {
                    DuePayFragment duePayFragment = DuePayFragment.this;
                    duePayFragment.showBaseView();
                    System.out.println((Object) data.getUrl());
                    if (Intrinsics.areEqual(data.getUrl(), "") || (mainCallBackListener = duePayFragment.listener) == null) {
                        return;
                    }
                    mainCallBackListener.openPaymentPage(data.getUrl());
                }
            }
        }));
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        DuePayFragmentBinding duePayFragmentBinding = get_binding();
        if (duePayFragmentBinding == null || (recyclerView = duePayFragmentBinding.rvDuePay) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        DuePayFragmentBinding duePayFragmentBinding = get_binding();
        if (duePayFragmentBinding == null || (recyclerView = duePayFragmentBinding.rvDuePay) == null) {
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

    @Override // in.etuwa.app.ui.due.duepay.DuePayAdapter.CallBack
    public void updateSelected(List<String> sel, List<String> total) {
        TextView textView;
        Intrinsics.checkNotNullParameter(sel, "sel");
        Intrinsics.checkNotNullParameter(total, "total");
        int size = total.size() - 1;
        double d = 0.0d;
        if (size >= 0) {
            int i = 0;
            while (true) {
                d += Double.parseDouble(total.get(i));
                if (i == size) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.selected = sel;
        this.total = d;
        DuePayFragmentBinding duePayFragmentBinding = get_binding();
        TextView textView2 = duePayFragmentBinding != null ? duePayFragmentBinding.tvDueTotal : null;
        if (textView2 != null) {
            textView2.setText(String.valueOf(d));
        }
        if (d <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            DuePayFragmentBinding duePayFragmentBinding2 = get_binding();
            textView = duePayFragmentBinding2 != null ? duePayFragmentBinding2.payDueBtn : null;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        DuePayFragmentBinding duePayFragmentBinding3 = get_binding();
        textView = duePayFragmentBinding3 != null ? duePayFragmentBinding3.payDueBtn : null;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }
}