package in.etuwa.app.ui.feepartial.hostel;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.data.model.hostel.HostelFee;
import in.etuwa.app.data.model.hostel.HostelFeePalaiResponse;
import in.etuwa.app.data.model.hostel.HostelMonth;
import in.etuwa.app.data.model.hostel.HostelMonthResponse;
import in.etuwa.app.data.model.hostel.HostelPalaiAdmission;
import in.etuwa.app.data.model.hostel.HostelPalaiTypesResponse;
import in.etuwa.app.data.model.hostel.HostelResponse;
import in.etuwa.app.data.model.hostel.partial.admission.HostelPartialAdmission;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.FragmentHostelPartialBinding;
import in.etuwa.app.helper.MainCallBackListener;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialogKt;
import in.etuwa.app.ui.feepartial.hostel.edit.HostelPartialEditDialog;
import in.etuwa.app.ui.hostel.palaihostel.HostelPalaiSpinnerAdapter;
import in.etuwa.app.ui.hostel.palaihostel.confirmpage.PalaiHostelFeeConfirmDialog;
import in.etuwa.app.ui.hostel.tkmhostel.fee.payconfirm.HostelFeeConfirmFragment;
import in.etuwa.app.ui.leave.student.StudentLeaveAdapter;
import in.etuwa.app.utils.RecycleExtKt;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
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
import kotlin.text.StringsKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: HostelPartialPayment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HostelPartialPayment extends BaseFragment implements HostelPartialAdmissionAdapter.CallBack, HostelPartialMonthlyAdapter.CallBack, PalaiHostelFeeConfirmDialog.FeeDetailListner, HostelFeeConfirmFragment.FeeDetailListner, HostelPartialEditDialog.FeeDetailListner {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentHostelPartialBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;

    /* JADX INFO: renamed from: adapter2$delegate, reason: from kotlin metadata */
    private final Lazy adapter2;
    private int amounts;
    private String date;
    private ArrayList<HostelPartialPayment> fee;
    private String fineAmount;
    private boolean flag;
    private ArrayList<HostelMonth> hostel;
    private ArrayList<HostelPalaiAdmission> hostelNew;
    private ArrayList<HostelPartialAdmission> hostelNewPartial;

    /* JADX INFO: renamed from: hostelPartialViewModel$delegate, reason: from kotlin metadata */
    private final Lazy hostelPartialViewModel;
    private MainCallBackListener listener;
    private String month;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private List<String> selected;

    /* JADX INFO: renamed from: spinnerAdapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerAdapter;
    private int total;
    private int totalAmount;
    private Integer type;
    private String url;
    private String year;

    @JvmStatic
    public static final HostelPartialPayment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // in.etuwa.app.ui.feepartial.hostel.edit.HostelPartialEditDialog.FeeDetailListner
    public void dismiss(ArrayList<HostelPartialAdmission> _fee, int position) {
        Intrinsics.checkNotNullParameter(_fee, "_fee");
    }

    @Override // in.etuwa.app.ui.feepartial.hostel.HostelPartialAdmissionAdapter.CallBack
    public void editBalance(int position) {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public HostelPartialPayment() {
        final HostelPartialPayment hostelPartialPayment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return hostelPartialPayment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(hostelPartialPayment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.hostelPartialViewModel = FragmentViewModelLazyKt.createViewModelLazy(hostelPartialPayment, Reflection.getOrCreateKotlinClass(HostelPartialViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(HostelPartialViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final HostelPartialPayment hostelPartialPayment2 = this;
        final Function0<ParametersHolder> function1 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment$spinnerAdapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        this.spinnerAdapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<HostelPalaiSpinnerAdapter>() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.hostel.palaihostel.HostelPalaiSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final HostelPalaiSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = hostelPartialPayment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(HostelPalaiSpinnerAdapter.class), b2, function1);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b3 = 0 == true ? 1 : 0;
        final byte b4 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<HostelPartialMonthlyAdapter>() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.feepartial.hostel.HostelPartialMonthlyAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final HostelPartialMonthlyAdapter invoke() {
                ComponentCallbacks componentCallbacks = hostelPartialPayment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(HostelPartialMonthlyAdapter.class), b3, b4);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode3 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b5 = 0 == true ? 1 : 0;
        final byte b6 = 0 == true ? 1 : 0;
        this.adapter2 = LazyKt.lazy(lazyThreadSafetyMode3, (Function0) new Function0<HostelPartialAdmissionAdapter>() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.feepartial.hostel.HostelPartialAdmissionAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final HostelPartialAdmissionAdapter invoke() {
                ComponentCallbacks componentCallbacks = hostelPartialPayment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(HostelPartialAdmissionAdapter.class), b5, b6);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode4 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b7 = 0 == true ? 1 : 0;
        final byte b8 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode4, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment$special$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = hostelPartialPayment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b7, b8);
            }
        });
        this.month = "";
        this.year = "";
        this.date = "";
        this.fee = new ArrayList<>();
        this.selected = new ArrayList();
        this.hostel = new ArrayList<>();
        this.hostelNew = new ArrayList<>();
        this.hostelNewPartial = new ArrayList<>();
        this.url = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HostelPartialViewModel getHostelPartialViewModel() {
        return (HostelPartialViewModel) this.hostelPartialViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HostelPalaiSpinnerAdapter getSpinnerAdapter() {
        return (HostelPalaiSpinnerAdapter) this.spinnerAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HostelPartialMonthlyAdapter getAdapter() {
        return (HostelPartialMonthlyAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HostelPartialAdmissionAdapter getAdapter2() {
        return (HostelPartialAdmissionAdapter) this.adapter2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getBinding, reason: from getter */
    public final FragmentHostelPartialBinding get_binding() {
        return this._binding;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    public final String getMonth() {
        return this.month;
    }

    public final void setMonth(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.month = str;
    }

    public final String getYear() {
        return this.year;
    }

    public final void setYear(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.year = str;
    }

    public final String getDate() {
        return this.date;
    }

    public final void setDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.date = str;
    }

    public final List<String> getSelected() {
        return this.selected;
    }

    public final void setSelected(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selected = list;
    }

    public final boolean getFlag() {
        return this.flag;
    }

    public final void setFlag(boolean z) {
        this.flag = z;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final int getTotal() {
        return this.total;
    }

    public final void setTotal(int i) {
        this.total = i;
    }

    public final int getTotalAmount() {
        return this.totalAmount;
    }

    public final void setTotalAmount(int i) {
        this.totalAmount = i;
    }

    public final int getAmounts() {
        return this.amounts;
    }

    public final void setAmounts(int i) {
        this.amounts = i;
    }

    public final String getFineAmount() {
        return this.fineAmount;
    }

    public final void setFineAmount(String str) {
        this.fineAmount = str;
    }

    public final Integer getType() {
        return this.type;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    /* JADX INFO: compiled from: HostelPartialPayment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/feepartial/hostel/HostelPartialPayment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/feepartial/hostel/HostelPartialPayment;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final HostelPartialPayment newInstance() {
            return new HostelPartialPayment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentHostelPartialBinding.inflate(inflater, container, false);
        FragmentHostelPartialBinding fragmentHostelPartialBinding = get_binding();
        if (fragmentHostelPartialBinding != null) {
            fragmentHostelPartialBinding.setHostelPartialViewModel(getHostelPartialViewModel());
        }
        FragmentHostelPartialBinding fragmentHostelPartialBinding2 = get_binding();
        if (fragmentHostelPartialBinding2 != null) {
            fragmentHostelPartialBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentHostelPartialBinding fragmentHostelPartialBinding3 = get_binding();
        if (fragmentHostelPartialBinding3 != null) {
            return fragmentHostelPartialBinding3.getRoot();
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
            activity.setTitle("Hostel Pay Fee");
        }
        hideBaseView();
        listenResponse();
        listenTypesesponse();
        getPreference().setNewLogin(false);
        FragmentHostelPartialBinding fragmentHostelPartialBinding = get_binding();
        Spinner spinner = fragmentHostelPartialBinding != null ? fragmentHostelPartialBinding.spinnerHostelFee : null;
        if (spinner != null) {
            spinner.setAdapter((SpinnerAdapter) getSpinnerAdapter());
        }
        listenMonthResponse();
        FragmentHostelPartialBinding fragmentHostelPartialBinding2 = get_binding();
        RecyclerView recyclerView = fragmentHostelPartialBinding2 != null ? fragmentHostelPartialBinding2.rvHostelFee : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        FragmentHostelPartialBinding fragmentHostelPartialBinding3 = get_binding();
        RecyclerView recyclerView2 = fragmentHostelPartialBinding3 != null ? fragmentHostelPartialBinding3.rvHostelFeeAdmission : null;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(getAdapter2());
        }
        getAdapter().setCallBack(this);
        getAdapter2().setCallBack(this);
        listenHostelPalaiResponse();
        getHostelPartialViewModel().getHostelPalaiFeeTypes();
        final HashMap map = new HashMap();
        final HashMap map2 = new HashMap();
        if (StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "kmea", false, 2, (Object) null)) {
            FragmentHostelPartialBinding fragmentHostelPartialBinding4 = get_binding();
            LinearLayout linearLayout = fragmentHostelPartialBinding4 != null ? fragmentHostelPartialBinding4.monthLayout : null;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            FragmentHostelPartialBinding fragmentHostelPartialBinding5 = get_binding();
            TextView textView2 = fragmentHostelPartialBinding5 != null ? fragmentHostelPartialBinding5.tvHostelTotal : null;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            FragmentHostelPartialBinding fragmentHostelPartialBinding6 = get_binding();
            LinearLayout linearLayout2 = fragmentHostelPartialBinding6 != null ? fragmentHostelPartialBinding6.monthLayout : null;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            FragmentHostelPartialBinding fragmentHostelPartialBinding7 = get_binding();
            TextView textView3 = fragmentHostelPartialBinding7 != null ? fragmentHostelPartialBinding7.tvHostelTotal : null;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        }
        FragmentHostelPartialBinding fragmentHostelPartialBinding8 = get_binding();
        Spinner spinner2 = fragmentHostelPartialBinding8 != null ? fragmentHostelPartialBinding8.spinnerHostelFee : null;
        if (spinner2 != null) {
            spinner2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment.setUp.1
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    LinearLayout linearLayout3;
                    FragmentHostelPartialBinding fragmentHostelPartialBinding9 = HostelPartialPayment.this.get_binding();
                    TextView textView4 = fragmentHostelPartialBinding9 != null ? fragmentHostelPartialBinding9.payNowBtn : null;
                    if (textView4 != null) {
                        textView4.setVisibility(8);
                    }
                    FragmentHostelPartialBinding fragmentHostelPartialBinding10 = HostelPartialPayment.this.get_binding();
                    TextView textView5 = fragmentHostelPartialBinding10 != null ? fragmentHostelPartialBinding10.tvHostelTotal : null;
                    if (textView5 != null) {
                        textView5.setText("0");
                    }
                    HostelPartialPayment hostelPartialPayment = HostelPartialPayment.this;
                    hostelPartialPayment.setType(Integer.valueOf(hostelPartialPayment.getSpinnerAdapter().getSemester(position).getId()));
                    Integer type = HostelPartialPayment.this.getType();
                    if (type != null && type.intValue() == 2) {
                        HostelPartialPayment.this.getHostelPartialViewModel().getHostelFee();
                        HostelPartialPayment.this.getHostelPartialViewModel().getHostelMonthFee();
                        FragmentHostelPartialBinding fragmentHostelPartialBinding11 = HostelPartialPayment.this.get_binding();
                        RecyclerView recyclerView3 = fragmentHostelPartialBinding11 != null ? fragmentHostelPartialBinding11.rvHostelFee : null;
                        if (recyclerView3 != null) {
                            recyclerView3.setVisibility(8);
                        }
                        FragmentHostelPartialBinding fragmentHostelPartialBinding12 = HostelPartialPayment.this.get_binding();
                        RecyclerView recyclerView4 = fragmentHostelPartialBinding12 != null ? fragmentHostelPartialBinding12.rvHostelFeeAdmission : null;
                        if (recyclerView4 != null) {
                            recyclerView4.setVisibility(8);
                        }
                        FragmentHostelPartialBinding fragmentHostelPartialBinding13 = HostelPartialPayment.this.get_binding();
                        LinearLayout linearLayout4 = fragmentHostelPartialBinding13 != null ? fragmentHostelPartialBinding13.swipeLayout : null;
                        if (linearLayout4 != null) {
                            linearLayout4.setVisibility(0);
                        }
                        FragmentHostelPartialBinding fragmentHostelPartialBinding14 = HostelPartialPayment.this.get_binding();
                        linearLayout3 = fragmentHostelPartialBinding14 != null ? fragmentHostelPartialBinding14.swipeLayout2 : null;
                        if (linearLayout3 == null) {
                            return;
                        }
                        linearLayout3.setVisibility(8);
                        return;
                    }
                    HostelPartialPayment.this.getHostelPartialViewModel().getHostelPalaiFee(String.valueOf(HostelPartialPayment.this.getType()));
                    FragmentHostelPartialBinding fragmentHostelPartialBinding15 = HostelPartialPayment.this.get_binding();
                    RecyclerView recyclerView5 = fragmentHostelPartialBinding15 != null ? fragmentHostelPartialBinding15.rvHostelFee : null;
                    if (recyclerView5 != null) {
                        recyclerView5.setVisibility(8);
                    }
                    FragmentHostelPartialBinding fragmentHostelPartialBinding16 = HostelPartialPayment.this.get_binding();
                    RecyclerView recyclerView6 = fragmentHostelPartialBinding16 != null ? fragmentHostelPartialBinding16.rvHostelFeeAdmission : null;
                    if (recyclerView6 != null) {
                        recyclerView6.setVisibility(0);
                    }
                    FragmentHostelPartialBinding fragmentHostelPartialBinding17 = HostelPartialPayment.this.get_binding();
                    LinearLayout linearLayout5 = fragmentHostelPartialBinding17 != null ? fragmentHostelPartialBinding17.swipeLayout : null;
                    if (linearLayout5 != null) {
                        linearLayout5.setVisibility(8);
                    }
                    FragmentHostelPartialBinding fragmentHostelPartialBinding18 = HostelPartialPayment.this.get_binding();
                    linearLayout3 = fragmentHostelPartialBinding18 != null ? fragmentHostelPartialBinding18.swipeLayout2 : null;
                    if (linearLayout3 == null) {
                        return;
                    }
                    linearLayout3.setVisibility(0);
                }
            });
        }
        System.out.println(this.selected.size());
        FragmentHostelPartialBinding fragmentHostelPartialBinding9 = get_binding();
        if (fragmentHostelPartialBinding9 == null || (textView = fragmentHostelPartialBinding9.payNowBtn) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HostelPartialPayment.setUp$lambda$0(map, map2, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x0550 A[LOOP:1: B:10:0x009c->B:31:0x0550, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x09b8 A[EDGE_INSN: B:46:0x09b8->B:43:0x09b8 BREAK  A[LOOP:1: B:10:0x009c->B:31:0x0550], SYNTHETIC] */
    public static final void setUp$lambda$0(HashMap map, HashMap feeReceipt, HostelPartialPayment this$0, View view) {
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
        HashMap feeCollection = map;
        Intrinsics.checkNotNullParameter(feeCollection, "$feeCollection");
        Intrinsics.checkNotNullParameter(feeReceipt, "$feeReceipt");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        map.clear();
        feeReceipt.clear();
        System.out.println((Object) "===============================================");
        System.out.println(this$0.selected);
        System.out.println(this$0.hostel);
        int size = this$0.selected.size();
        System.out.println(this$0.selected);
        System.out.println(size);
        Integer num = this$0.type;
        String str10 = "HostelFeeReceipt[amount]";
        String str11 = "HostelFeeReceipt[fine_amount]";
        String str12 = "list is below";
        String str13 = "HostelFeeReceipt[receipt_date]";
        String str14 = "5";
        String str15 = "Transaction[method]";
        String str16 = "payment";
        String str17 = "][feegroup_id]";
        String str18 = "HostelFeeCollection[";
        String str19 = "][amount]";
        if (num != null) {
            String str20 = "][";
            if (num.intValue() == 2) {
                int i = size - 1;
                if (i >= 0) {
                    int i2 = 0;
                    while (true) {
                        int i3 = i;
                        if (Intrinsics.areEqual(this$0.selected.get(i2), "true")) {
                            ArrayList<HostelFee> payment = this$0.hostel.get(i2).getPayment();
                            int size2 = payment.size();
                            String str21 = str18;
                            HashMap map2 = feeReceipt;
                            map2.put(str16, StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
                            map2.put(str15, str14);
                            str4 = str14;
                            map2.put(str13, this$0.date);
                            System.out.println((Object) str12);
                            System.out.println(payment);
                            String str22 = str12;
                            str3 = str13;
                            str2 = str22;
                            str5 = str15;
                            System.out.println((Object) ("amount at " + i2 + " is " + payment.get(0).getAmount()));
                            System.out.println(payment.get(0).getPayable());
                            System.out.println(payment.get(0).getPaid());
                            int i4 = size2 + (-1);
                            if (i4 >= 0) {
                                int i5 = 0;
                                while (true) {
                                    if (Intrinsics.areEqual(payment.get(i5).getName(), "Fine") || Intrinsics.areEqual(payment.get(i5).getName(), "Sub Total") || Intrinsics.areEqual(payment.get(i5).getName(), "Total")) {
                                        str20 = str20;
                                        str6 = str21;
                                        str7 = str19;
                                    } else {
                                        map2.put("HostelFeeReceipt[fine_amount]", String.valueOf(((double) ((int) payment.get(i5).getAmount())) - (payment.get(i5).getPayable() + ((double) payment.get(i5).getPaid()))));
                                        map2.put("HostelFeeReceipt[total_amount]", String.valueOf(payment.get(i5).getAmount()));
                                        map2.put(str10, String.valueOf(payment.get(i5).getBalance()));
                                        HashMap map3 = feeCollection;
                                        String year = this$0.hostel.get(i2).getYear();
                                        String month = this$0.hostel.get(i2).getMonth();
                                        String feehead_id = payment.get(i5).getFeehead_id();
                                        str6 = str21;
                                        StringBuilder sb = new StringBuilder(str6);
                                        sb.append(year);
                                        str20 = str20;
                                        sb.append(str20);
                                        sb.append(month);
                                        sb.append(str20);
                                        sb.append(feehead_id);
                                        String str23 = str19;
                                        sb.append(str23);
                                        map3.put(sb.toString(), String.valueOf(payment.get(i5).getAmount()));
                                        str7 = str23;
                                        map3.put(str6 + this$0.hostel.get(i2).getYear() + str20 + this$0.hostel.get(i2).getMonth() + str20 + payment.get(i5).getFeehead_id() + str17, payment.get(i5).getFeeheadgroup_id());
                                        map3.put(str6 + this$0.hostel.get(i2).getYear() + str20 + this$0.hostel.get(i2).getMonth() + str20 + payment.get(i5).getFeehead_id() + "][feehead_id]", payment.get(i5).getFeehead_id());
                                        map3.put(str6 + this$0.hostel.get(i2).getYear() + str20 + this$0.hostel.get(i2).getMonth() + str20 + payment.get(i5).getFeehead_id() + "][tenant_id]", payment.get(i5).getTenant_id());
                                        map3.put(str6 + this$0.hostel.get(i2).getYear() + str20 + this$0.hostel.get(i2).getMonth() + str20 + payment.get(i5).getFeehead_id() + "][installment]", String.valueOf(payment.get(i5).getInstallment()));
                                        map3.put(str6 + this$0.hostel.get(i2).getYear() + str20 + this$0.hostel.get(i2).getMonth() + str20 + payment.get(i5).getFeehead_id() + "][user_id]", payment.get(i5).getUser_id());
                                        map3.put(str6 + this$0.hostel.get(i2).getYear() + str20 + this$0.hostel.get(i2).getMonth() + str20 + payment.get(i5).getFeehead_id() + "][status]", String.valueOf(payment.get(i5).getStatus()));
                                        map3.put(str6 + this$0.hostel.get(i2).getYear() + str20 + this$0.hostel.get(i2).getMonth() + str20 + payment.get(i5).getFeehead_id() + "][feetype]", payment.get(i5).getFeetype());
                                        map3.put(str6 + this$0.hostel.get(i2).getYear() + str20 + this$0.hostel.get(i2).getMonth() + str20 + payment.get(i5).getFeehead_id() + "][hostel_id]", payment.get(i5).getHostel_id());
                                        map3.put(str6 + this$0.hostel.get(i2).getYear() + str20 + this$0.hostel.get(i2).getMonth() + str20 + payment.get(i5).getFeehead_id() + "][month]", this$0.hostel.get(i2).getMonth());
                                        map3.put(str6 + this$0.hostel.get(i2).getYear() + str20 + this$0.hostel.get(i2).getMonth() + str20 + payment.get(i5).getFeehead_id() + "][year]", this$0.hostel.get(i2).getYear());
                                    }
                                    if (i5 == i4) {
                                        break;
                                    }
                                    i5++;
                                    str21 = str6;
                                    str10 = str10;
                                    str19 = str7;
                                    map2 = map2;
                                    str16 = str16;
                                    feeCollection = map;
                                    str20 = str20;
                                }
                            } else {
                                str6 = str21;
                            }
                            i = i3;
                            if (i2 != i) {
                                break;
                            }
                            i2++;
                            str18 = str6;
                            str10 = str10;
                            str19 = str7;
                            str12 = str2;
                            str13 = str3;
                            str15 = str5;
                            str16 = str16;
                            feeCollection = map;
                            str20 = str20;
                            str14 = str4;
                        } else {
                            str2 = str12;
                            str3 = str13;
                            str4 = str14;
                            str5 = str15;
                            str6 = str18;
                        }
                        str7 = str19;
                        str10 = str10;
                        i = i3;
                        if (i2 != i) {
                            break;
                            break;
                        }
                        i2++;
                        str18 = str6;
                        str10 = str10;
                        str19 = str7;
                        str12 = str2;
                        str13 = str3;
                        str15 = str5;
                        str16 = str16;
                        feeCollection = map;
                        str20 = str20;
                        str14 = str4;
                    }
                }
            } else {
                str = str20;
            }
            this$0.getHostelPartialViewModel().getHostelFee(map, feeReceipt);
            this$0.listenUrlResponse();
        }
        str = "][";
        String str24 = str19;
        Object obj2 = "HostelFeeReceipt[amount]";
        ArrayList<in.etuwa.app.data.model.hostel.partial.admission.HostelPartialPayment> items = this$0.getAdapter2().getItems();
        int size3 = items.size();
        HashMap map4 = feeReceipt;
        map4.put("payment", StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
        map4.put("fee_group_type", StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
        String str25 = "fine_" + this$0.date;
        String str26 = this$0.fineAmount;
        Intrinsics.checkNotNull(str26);
        map4.put(str25, str26);
        map4.put("Transaction[method]", "5");
        map4.put("HostelFeeReceipt[receipt_date]", this$0.date);
        System.out.println((Object) "list is below");
        System.out.println(items);
        int i6 = size3 - 1;
        if (i6 >= 0) {
            int i7 = 0;
            while (true) {
                if (items.get(i7).is_selected()) {
                    map4.put(str11, String.valueOf(Integer.parseInt(items.get(i7).getAmount()) - (items.get(i7).getBalance() + items.get(i7).getPaid())));
                    map4.put("HostelFeeReceipt[total_amount]", items.get(i7).getAmount());
                    obj = obj2;
                    map4.put(obj, String.valueOf(items.get(i7).getBalance()));
                    HashMap map5 = map;
                    String y = items.get(i7).getY();
                    String m = items.get(i7).getM();
                    String feehead_id2 = items.get(i7).getFeehead_id();
                    StringBuilder sb2 = new StringBuilder(str18);
                    sb2.append(y);
                    sb2.append(str);
                    sb2.append(m);
                    sb2.append(str);
                    sb2.append(feehead_id2);
                    str9 = str24;
                    sb2.append(str9);
                    map5.put(sb2.toString(), String.valueOf(items.get(i7).getBalance()));
                    String y2 = items.get(i7).getY();
                    String m2 = items.get(i7).getM();
                    String feehead_id3 = items.get(i7).getFeehead_id();
                    StringBuilder sb3 = new StringBuilder(str18);
                    sb3.append(y2);
                    sb3.append(str);
                    sb3.append(m2);
                    sb3.append(str);
                    sb3.append(feehead_id3);
                    str8 = str17;
                    sb3.append(str8);
                    map5.put(sb3.toString(), items.get(i7).getFeeheadgroup_id());
                    map5.put(str18 + items.get(i7).getY() + str + items.get(i7).getM() + str + items.get(i7).getFeehead_id() + "][feehead_id]", items.get(i7).getFeehead_id());
                    map5.put(str18 + items.get(i7).getY() + str + items.get(i7).getM() + str + items.get(i7).getFeehead_id() + "][tenant_id]", items.get(i7).getTenant_id());
                    map5.put(str18 + items.get(i7).getY() + str + items.get(i7).getM() + str + items.get(i7).getFeehead_id() + "][installment]", String.valueOf(items.get(i7).getInstallment()));
                    map5.put(str18 + items.get(i7).getY() + str + items.get(i7).getM() + str + items.get(i7).getFeehead_id() + "][user_id]", items.get(i7).getUser_id());
                    map5.put(str18 + items.get(i7).getY() + str + items.get(i7).getM() + str + items.get(i7).getFeehead_id() + "][status]", String.valueOf(items.get(i7).getStatus()));
                    map5.put(str18 + items.get(i7).getY() + str + items.get(i7).getM() + str + items.get(i7).getFeehead_id() + "][feetype]", items.get(i7).getFeetype());
                    map5.put(str18 + items.get(i7).getY() + str + items.get(i7).getM() + str + items.get(i7).getFeehead_id() + "][hostel_id]", items.get(i7).getHostel_id());
                    map5.put(str18 + items.get(i7).getY() + str + items.get(i7).getM() + str + items.get(i7).getFeehead_id() + "][month]", items.get(i7).getM());
                    map5.put(str18 + items.get(i7).getY() + str + items.get(i7).getM() + str + items.get(i7).getFeehead_id() + "][year]", items.get(i7).getY());
                    map5.put("HostelFeeCollection[" + items.get(i7).getY() + str + items.get(i7).getM() + str + items.get(i7).getFeehead_id() + "][scholarship_amount]", String.valueOf(items.get(i7).getScholarship()));
                } else {
                    str8 = str17;
                    obj = obj2;
                    str9 = str24;
                }
                if (i7 == i6) {
                    break;
                }
                i7++;
                obj2 = obj;
                str24 = str9;
                str11 = str11;
                str17 = str8;
            }
        }
        System.out.println(feeReceipt);
        System.out.println(feeReceipt);
        this$0.getHostelPartialViewModel().getHostelFee(map, feeReceipt);
        this$0.listenUrlResponse();
    }

    private final void listenResponse() {
        getHostelPartialViewModel().getResponse().observe(getViewLifecycleOwner(), new HostelPartialPayment$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends HostelResponse>, Unit>() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment.listenResponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment$listenResponse$1$WhenMappings */
            /* JADX INFO: compiled from: HostelPartialPayment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Resource<? extends HostelResponse> resource) {
                invoke2((Resource<HostelResponse>) resource);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Resource<HostelResponse> resource) {
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        HostelPartialPayment.this.showProgress();
                        return;
                    }
                    if (i == 3) {
                        HostelPartialPayment.this.hideProgress();
                        HostelPartialPayment.this.showBaseView();
                        return;
                    } else {
                        if (i != 4) {
                            return;
                        }
                        HostelPartialPayment.this.hideProgress();
                        HostelPartialPayment.this.showBaseView();
                        return;
                    }
                }
                HostelPartialPayment.this.hideProgress();
                HostelResponse data = resource.getData();
                if (data != null) {
                    HostelPartialPayment hostelPartialPayment = HostelPartialPayment.this;
                    hostelPartialPayment.showBaseView();
                    FragmentHostelPartialBinding fragmentHostelPartialBinding = hostelPartialPayment.get_binding();
                    TextView textView = fragmentHostelPartialBinding != null ? fragmentHostelPartialBinding.roomNo : null;
                    if (textView != null) {
                        textView.setText(data.getRoomNo());
                    }
                    FragmentHostelPartialBinding fragmentHostelPartialBinding2 = hostelPartialPayment.get_binding();
                    TextView textView2 = fragmentHostelPartialBinding2 != null ? fragmentHostelPartialBinding2.joinDate : null;
                    if (textView2 != null) {
                        textView2.setText(data.getJoinDate());
                    }
                    FragmentHostelPartialBinding fragmentHostelPartialBinding3 = hostelPartialPayment.get_binding();
                    TextView textView3 = fragmentHostelPartialBinding3 != null ? fragmentHostelPartialBinding3.hostelTv : null;
                    if (textView3 != null) {
                        textView3.setText(data.getHostel());
                    }
                    try {
                        hostelPartialPayment.setMonth(data.getMonth());
                        hostelPartialPayment.setYear(data.getYear());
                    } catch (NullPointerException unused) {
                    }
                }
            }
        }));
    }

    private final void listenMonthResponse() {
        getHostelPartialViewModel().getMonthResponse().observe(getViewLifecycleOwner(), new HostelPartialPayment$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends HostelMonthResponse>, Unit>() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment.listenMonthResponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment$listenMonthResponse$1$WhenMappings */
            /* JADX INFO: compiled from: HostelPartialPayment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Resource<? extends HostelMonthResponse> resource) {
                invoke2((Resource<HostelMonthResponse>) resource);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Resource<HostelMonthResponse> resource) {
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        HostelPartialPayment.this.showProgress();
                        return;
                    }
                    if (i == 3) {
                        HostelPartialPayment.this.hideProgress();
                        HostelPartialPayment.this.showBaseView();
                        return;
                    } else {
                        if (i != 4) {
                            return;
                        }
                        HostelPartialPayment.this.hideProgress();
                        HostelPartialPayment.this.showBaseView();
                        return;
                    }
                }
                HostelPartialPayment.this.hideProgress();
                HostelMonthResponse data = resource.getData();
                if (data != null) {
                    HostelPartialPayment hostelPartialPayment = HostelPartialPayment.this;
                    hostelPartialPayment.showBaseView();
                    try {
                        HostelPartialMonthlyAdapter adapter = hostelPartialPayment.getAdapter();
                        ArrayList<HostelMonth> hostel = data.getHostel();
                        Integer type = hostelPartialPayment.getType();
                        Intrinsics.checkNotNull(type);
                        adapter.addItems(hostel, type.intValue());
                        hostelPartialPayment.hostel = data.getHostel();
                        hostelPartialPayment.setDate(data.getDate());
                    } catch (NullPointerException unused) {
                    }
                }
            }
        }));
    }

    private final void listenTypesesponse() {
        getHostelPartialViewModel().getHostelPalaiFeeTypesResponse().observe(getViewLifecycleOwner(), new HostelPartialPayment$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends HostelPalaiTypesResponse>, Unit>() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment.listenTypesesponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment$listenTypesesponse$1$WhenMappings */
            /* JADX INFO: compiled from: HostelPartialPayment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Resource<? extends HostelPalaiTypesResponse> resource) {
                invoke2((Resource<HostelPalaiTypesResponse>) resource);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Resource<HostelPalaiTypesResponse> resource) {
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        HostelPartialPayment.this.showProgress();
                        return;
                    }
                    if (i == 3) {
                        HostelPartialPayment.this.hideProgress();
                        HostelPartialPayment.this.showBaseView();
                        return;
                    } else {
                        if (i != 4) {
                            return;
                        }
                        HostelPartialPayment.this.hideProgress();
                        HostelPartialPayment.this.showBaseView();
                        return;
                    }
                }
                HostelPartialPayment.this.hideProgress();
                HostelPalaiTypesResponse data = resource.getData();
                if (data != null) {
                    HostelPartialPayment hostelPartialPayment = HostelPartialPayment.this;
                    hostelPartialPayment.showBaseView();
                    try {
                        hostelPartialPayment.getSpinnerAdapter().addItems(data.getTypes());
                    } catch (NullPointerException unused) {
                        FragmentHostelPartialBinding fragmentHostelPartialBinding = hostelPartialPayment.get_binding();
                        RecyclerView recyclerView = fragmentHostelPartialBinding != null ? fragmentHostelPartialBinding.rvHostelFee : null;
                        if (recyclerView == null) {
                            return;
                        }
                        recyclerView.setVisibility(8);
                    }
                }
            }
        }));
    }

    private final void listenHostelPalaiResponse() {
        getHostelPartialViewModel().getHostelPalaiFeeResponse().observe(getViewLifecycleOwner(), new HostelPartialPayment$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends HostelPartialAdmission>, Unit>() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment.listenHostelPalaiResponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment$listenHostelPalaiResponse$1$WhenMappings */
            /* JADX INFO: compiled from: HostelPartialPayment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Resource<? extends HostelPartialAdmission> resource) {
                invoke2((Resource<HostelPartialAdmission>) resource);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Resource<HostelPartialAdmission> resource) {
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        HostelPartialPayment.this.showProgress();
                        return;
                    }
                    if (i == 3) {
                        HostelPartialPayment.this.hideProgress();
                        HostelPartialPayment.this.showBaseView();
                        return;
                    } else {
                        if (i != 4) {
                            return;
                        }
                        HostelPartialPayment.this.hideProgress();
                        HostelPartialPayment.this.showBaseView();
                        return;
                    }
                }
                HostelPartialPayment.this.hideProgress();
                HostelPartialAdmission data = resource.getData();
                if (data != null) {
                    HostelPartialPayment hostelPartialPayment = HostelPartialPayment.this;
                    hostelPartialPayment.showBaseView();
                    try {
                        hostelPartialPayment.getAdapter2().addAdmsnItems(data.getPayment());
                        hostelPartialPayment.setDate(data.getDate());
                        hostelPartialPayment.setFineAmount(data.getFine());
                    } catch (NullPointerException unused) {
                        FragmentHostelPartialBinding fragmentHostelPartialBinding = hostelPartialPayment.get_binding();
                        RecyclerView recyclerView = fragmentHostelPartialBinding != null ? fragmentHostelPartialBinding.rvHostelFee : null;
                        if (recyclerView == null) {
                            return;
                        }
                        recyclerView.setVisibility(8);
                    }
                }
            }
        }));
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        FragmentHostelPartialBinding fragmentHostelPartialBinding = get_binding();
        if (fragmentHostelPartialBinding == null || (recyclerView = fragmentHostelPartialBinding.rvHostelFee) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        FragmentHostelPartialBinding fragmentHostelPartialBinding = get_binding();
        if (fragmentHostelPartialBinding == null || (recyclerView = fragmentHostelPartialBinding.rvHostelFee) == null) {
            return;
        }
        RecycleExtKt.hide(recyclerView);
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

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    @Override // in.etuwa.app.ui.feepartial.hostel.HostelPartialAdmissionAdapter.CallBack, in.etuwa.app.ui.feepartial.hostel.HostelPartialMonthlyAdapter.CallBack
    public void selectedIds(int total, int type) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        HostelFeeConfirmFragment hostelFeeConfirmFragmentNewInstance = HostelFeeConfirmFragment.INSTANCE.newInstance(total, type);
        hostelFeeConfirmFragmentNewInstance.setCallBack3(this);
        hostelFeeConfirmFragmentNewInstance.show(childFragmentManager, (String) null);
    }

    @Override // in.etuwa.app.ui.feepartial.hostel.HostelPartialAdmissionAdapter.CallBack, in.etuwa.app.ui.feepartial.hostel.HostelPartialMonthlyAdapter.CallBack
    public void updateSelected(List<String> sel, List<String> total) {
        TextView textView;
        Intrinsics.checkNotNullParameter(sel, "sel");
        Intrinsics.checkNotNullParameter(total, "total");
        int size = total.size() - 1;
        int i = 0;
        if (size >= 0) {
            int i2 = 0;
            while (true) {
                i += Integer.parseInt(total.get(i2));
                if (i2 == size) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.selected.clear();
        this.selected = sel;
        this.total = i;
        FragmentHostelPartialBinding fragmentHostelPartialBinding = get_binding();
        TextView textView2 = fragmentHostelPartialBinding != null ? fragmentHostelPartialBinding.tvHostelTotal : null;
        if (textView2 != null) {
            textView2.setText(String.valueOf(i));
        }
        if (i <= 0) {
            if (StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "kmea", false, 2, (Object) null)) {
                FragmentHostelPartialBinding fragmentHostelPartialBinding2 = get_binding();
                textView = fragmentHostelPartialBinding2 != null ? fragmentHostelPartialBinding2.payNowBtn : null;
                if (textView == null) {
                    return;
                }
                textView.setVisibility(8);
                return;
            }
            return;
        }
        if (StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "kmea", false, 2, (Object) null)) {
            FragmentHostelPartialBinding fragmentHostelPartialBinding3 = get_binding();
            textView = fragmentHostelPartialBinding3 != null ? fragmentHostelPartialBinding3.payNowBtn : null;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        FragmentHostelPartialBinding fragmentHostelPartialBinding4 = get_binding();
        textView = fragmentHostelPartialBinding4 != null ? fragmentHostelPartialBinding4.payNowBtn : null;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    @Override // in.etuwa.app.ui.feepartial.hostel.HostelPartialAdmissionAdapter.CallBack, in.etuwa.app.ui.feepartial.hostel.HostelPartialMonthlyAdapter.CallBack
    public void kmeaFees(int position) {
        MainCallBackListener mainCallBackListener;
        if (!StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "kmea", false, 2, (Object) null) || (mainCallBackListener = this.listener) == null) {
            return;
        }
        mainCallBackListener.showKmeaHostelFragment(position);
    }

    @Override // in.etuwa.app.ui.feepartial.hostel.HostelPartialAdmissionAdapter.CallBack
    public void checkBoxClicked() {
        TextView textView;
        ArrayList<in.etuwa.app.data.model.hostel.partial.admission.HostelPartialPayment> items = getAdapter2().getItems();
        int size = items.size();
        int i = 0;
        int payable = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (items.get(i).is_selected()) {
                payable += items.get(i).getPayable();
            }
            FragmentHostelPartialBinding fragmentHostelPartialBinding = get_binding();
            textView = fragmentHostelPartialBinding != null ? fragmentHostelPartialBinding.tvHostelTotal : null;
            if (textView != null) {
                textView.setText(String.valueOf(payable));
            }
            i++;
        }
        if (payable > 0) {
            FragmentHostelPartialBinding fragmentHostelPartialBinding2 = get_binding();
            textView = fragmentHostelPartialBinding2 != null ? fragmentHostelPartialBinding2.payNowBtn : null;
            if (textView != null) {
                textView.setVisibility(0);
            }
            this.total = payable;
            return;
        }
        FragmentHostelPartialBinding fragmentHostelPartialBinding3 = get_binding();
        textView = fragmentHostelPartialBinding3 != null ? fragmentHostelPartialBinding3.payNowBtn : null;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // in.etuwa.app.ui.feepartial.hostel.HostelPartialAdmissionAdapter.CallBack
    public void calculateTotal() {
        System.out.println((Object) "hjkl");
    }

    @Override // in.etuwa.app.ui.hostel.palaihostel.confirmpage.PalaiHostelFeeConfirmDialog.FeeDetailListner, in.etuwa.app.ui.hostel.tkmhostel.fee.payconfirm.HostelFeeConfirmFragment.FeeDetailListner
    public void dismiss() {
        getHostelPartialViewModel().getHostelFee();
        getHostelPartialViewModel().getHostelMonthFee();
    }

    @Override // in.etuwa.app.ui.hostel.palaihostel.confirmpage.PalaiHostelFeeConfirmDialog.FeeDetailListner
    public void openPaymentPage(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        MainCallBackListener mainCallBackListener = this.listener;
        if (mainCallBackListener != null) {
            mainCallBackListener.openPaymentPage(url);
        }
    }

    private final void listenUrlResponse() {
        getHostelPartialViewModel().getUrlResponse().observe(getViewLifecycleOwner(), new HostelPartialPayment$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends HostelFeePalaiResponse>, Unit>() { // from class: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment.listenUrlResponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.feepartial.hostel.HostelPartialPayment$listenUrlResponse$1$WhenMappings */
            /* JADX INFO: compiled from: HostelPartialPayment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Resource<? extends HostelFeePalaiResponse> resource) {
                invoke2((Resource<HostelFeePalaiResponse>) resource);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Resource<HostelFeePalaiResponse> resource) {
                MainCallBackListener mainCallBackListener;
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        HostelPartialPayment.this.showProgress();
                        return;
                    }
                    if (i == 3) {
                        HostelPartialPayment.this.hideProgress();
                        HostelPartialPayment.this.showBaseView();
                        return;
                    } else {
                        if (i != 4) {
                            return;
                        }
                        HostelPartialPayment.this.hideProgress();
                        HostelPartialPayment.this.showBaseView();
                        return;
                    }
                }
                HostelPartialPayment.this.hideProgress();
                HostelFeePalaiResponse data = resource.getData();
                if (data != null) {
                    HostelPartialPayment hostelPartialPayment = HostelPartialPayment.this;
                    hostelPartialPayment.showBaseView();
                    System.out.println((Object) data.getUrl());
                    Integer type = hostelPartialPayment.getType();
                    if (type != null && type.intValue() == 2 && !Intrinsics.areEqual(data.getUrl(), "")) {
                        FragmentManager childFragmentManager = hostelPartialPayment.getChildFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
                        PalaiHostelFeeConfirmDialog palaiHostelFeeConfirmDialogNewInstance = PalaiHostelFeeConfirmDialog.INSTANCE.newInstance(String.valueOf(data.getTotal()), String.valueOf(data.getFine()), String.valueOf(data.getSubtotal()), data.getUrl());
                        palaiHostelFeeConfirmDialogNewInstance.setCallBack2(hostelPartialPayment);
                        palaiHostelFeeConfirmDialogNewInstance.show(childFragmentManager, (String) null);
                    }
                    Integer type2 = hostelPartialPayment.getType();
                    if (type2 == null || type2.intValue() != 1 || Intrinsics.areEqual(data.getUrl(), "") || (mainCallBackListener = hostelPartialPayment.listener) == null) {
                        return;
                    }
                    mainCallBackListener.openPaymentPage(data.getUrl());
                }
            }
        }));
    }
}