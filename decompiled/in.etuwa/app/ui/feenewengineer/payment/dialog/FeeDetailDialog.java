package in.etuwa.app.ui.feenewengineer.payment.dialog;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.data.model.feeengineer.payment.FeeEngineer;
import in.etuwa.app.data.model.feeengineer.payment.FeeEngineerInstallment;
import in.etuwa.app.data.model.feeengineer.payment.FeeEngineerResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.DialogEngineerFeeEtailBinding;
import in.etuwa.app.ui.base.BaseDialog;
import in.etuwa.app.ui.feemedical.FeeMedicalFragment;
import in.etuwa.app.ui.feenewengineer.payment.FeeEngineerFragment;
import in.etuwa.app.ui.hostel.tkmhostel.fee.payconfirm.HostelFeeConfirmFragmentKt;
import in.etuwa.app.ui.hostel.tkmhostel.fee.payconfirm.HostelFeesAdapter;
import in.etuwa.app.ui.leave.student.StudentLeaveAdapter;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: FeeDetailDialog.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class FeeDetailDialog extends BaseDialog implements HostelFeesAdapter.CallBack, FeeDetailAdapter.CallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private DialogEngineerFeeEtailBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;

    /* JADX INFO: renamed from: feeDetailViewModelViewModel$delegate, reason: from kotlin metadata */
    private final Lazy feeDetailViewModelViewModel;
    private FeeDetailListner listener;
    private String month;
    private final HashMap<String, String> monthHashMap;
    private Integer pos;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private String year;

    /* JADX INFO: compiled from: FeeDetailDialog.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lin/etuwa/app/ui/feenewengineer/payment/dialog/FeeDetailDialog$FeeDetailListner;", "", "dismiss", "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface FeeDetailListner {
        void dismiss();
    }

    @JvmStatic
    public static final FeeDetailDialog newInstance(int i) {
        return INSTANCE.newInstance(i);
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.hostel.tkmhostel.fee.payconfirm.HostelFeesAdapter.CallBack, in.etuwa.app.ui.feenewengineer.payment.dialog.FeeDetailAdapter.CallBack
    public void selectedIds(HashMap<String, String> months) {
        Intrinsics.checkNotNullParameter(months, "months");
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void showProgress() {
    }

    public FeeDetailDialog() {
        final FeeDetailDialog feeDetailDialog = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.feenewengineer.payment.dialog.FeeDetailDialog$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return feeDetailDialog;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(feeDetailDialog);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.feeDetailViewModelViewModel = FragmentViewModelLazyKt.createViewModelLazy(feeDetailDialog, Reflection.getOrCreateKotlinClass(FeeDetailViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.feenewengineer.payment.dialog.FeeDetailDialog$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.feenewengineer.payment.dialog.FeeDetailDialog$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(FeeDetailViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final FeeDetailDialog feeDetailDialog2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<FeeDetailAdapter>() { // from class: in.etuwa.app.ui.feenewengineer.payment.dialog.FeeDetailDialog$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.feenewengineer.payment.dialog.FeeDetailAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final FeeDetailAdapter invoke() {
                ComponentCallbacks componentCallbacks = feeDetailDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(FeeDetailAdapter.class), b2, b3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.feenewengineer.payment.dialog.FeeDetailDialog$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = feeDetailDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b4, b5);
            }
        });
        this.month = "";
        this.year = "";
        this.monthHashMap = new HashMap<>();
    }

    private final FeeDetailViewModel getFeeDetailViewModelViewModel() {
        return (FeeDetailViewModel) this.feeDetailViewModelViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FeeDetailAdapter getAdapter() {
        return (FeeDetailAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getBinding, reason: from getter */
    public final DialogEngineerFeeEtailBinding get_binding() {
        return this._binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPrefManager getPreference() {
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

    public final HashMap<String, String> getMonthHashMap() {
        return this.monthHashMap;
    }

    public final Integer getPos() {
        return this.pos;
    }

    public final void setPos(Integer num) {
        this.pos = num;
    }

    /* JADX INFO: compiled from: FeeDetailDialog.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lin/etuwa/app/ui/feenewengineer/payment/dialog/FeeDetailDialog$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/feenewengineer/payment/dialog/FeeDetailDialog;", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final FeeDetailDialog newInstance(int position) {
            FeeDetailDialog feeDetailDialog = new FeeDetailDialog();
            Bundle bundle = new Bundle();
            bundle.putInt(HostelFeeConfirmFragmentKt.ARG_MONTHS, position);
            feeDetailDialog.setArguments(bundle);
            return feeDetailDialog;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.pos = Integer.valueOf(arguments.getInt(HostelFeeConfirmFragmentKt.ARG_MONTHS));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DialogEngineerFeeEtailBinding.inflate(inflater, container, false);
        DialogEngineerFeeEtailBinding dialogEngineerFeeEtailBinding = get_binding();
        if (dialogEngineerFeeEtailBinding != null) {
            dialogEngineerFeeEtailBinding.setFeeDetailViewModelViewModel(getFeeDetailViewModelViewModel());
        }
        DialogEngineerFeeEtailBinding dialogEngineerFeeEtailBinding2 = get_binding();
        if (dialogEngineerFeeEtailBinding2 != null) {
            dialogEngineerFeeEtailBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        DialogEngineerFeeEtailBinding dialogEngineerFeeEtailBinding3 = get_binding();
        if (dialogEngineerFeeEtailBinding3 != null) {
            return dialogEngineerFeeEtailBinding3.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        System.out.println((Object) ("===========================" + this.monthHashMap));
        setUp();
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void setUp() {
        System.out.println((Object) "=====================");
        System.out.println(this.pos);
        DialogEngineerFeeEtailBinding dialogEngineerFeeEtailBinding = get_binding();
        RecyclerView recyclerView = dialogEngineerFeeEtailBinding != null ? dialogEngineerFeeEtailBinding.rvHostelFee : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        getAdapter().setCallBack(this);
        if (StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "christ", false, 2, (Object) null)) {
            getFeeDetailViewModelViewModel().getFeesNew(StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
            listenNewResponse();
        } else if (StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "kmea", false, 2, (Object) null)) {
            getFeeDetailViewModelViewModel().getFeesKmea(getPreference().getBatchId());
            listenKmeaResponse();
        } else {
            getFeeDetailViewModelViewModel().getFees();
            listenResponse();
        }
    }

    private final void listenNewResponse() {
        getFeeDetailViewModelViewModel().getNewResponse().observe(getViewLifecycleOwner(), new FeeDetailDialog$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends FeeEngineerResponse>, Unit>() { // from class: in.etuwa.app.ui.feenewengineer.payment.dialog.FeeDetailDialog.listenNewResponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.feenewengineer.payment.dialog.FeeDetailDialog$listenNewResponse$1$WhenMappings */
            /* JADX INFO: compiled from: FeeDetailDialog.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Resource<? extends FeeEngineerResponse> resource) {
                invoke2((Resource<FeeEngineerResponse>) resource);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Resource<FeeEngineerResponse> resource) {
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        FeeDetailDialog.this.showProgress();
                        return;
                    } else if (i == 3) {
                        FeeDetailDialog.this.hideProgress();
                        return;
                    } else {
                        if (i != 4) {
                            return;
                        }
                        FeeDetailDialog.this.hideProgress();
                        return;
                    }
                }
                FeeDetailDialog.this.hideProgress();
                FeeEngineerResponse data = resource.getData();
                if (data != null) {
                    FeeDetailDialog feeDetailDialog = FeeDetailDialog.this;
                    FeeDetailAdapter adapter = feeDetailDialog.getAdapter();
                    ArrayList<FeeEngineer> fees = data.getFees();
                    Integer pos = feeDetailDialog.getPos();
                    FeeEngineer feeEngineer = (FeeEngineer) CollectionsKt.getOrNull(fees, pos != null ? pos.intValue() : 0);
                    ArrayList<FeeEngineerInstallment> installments = feeEngineer != null ? feeEngineer.getInstallments() : null;
                    if (installments == null) {
                        installments = CollectionsKt.emptyList();
                    }
                    ArrayList<FeeEngineerInstallment> arrayList = new ArrayList<>((Collection<? extends FeeEngineerInstallment>) installments);
                    Integer pos2 = feeDetailDialog.getPos();
                    adapter.addItems(arrayList, Integer.valueOf(pos2 != null ? pos2.intValue() : 0), feeDetailDialog.getPreference().getBaseUrl());
                    System.out.println((Object) "=======testing========");
                    ArrayList<FeeEngineer> fees2 = data.getFees();
                    Integer pos3 = feeDetailDialog.getPos();
                    Intrinsics.checkNotNull(pos3);
                    System.out.println(fees2.get(pos3.intValue()));
                    DialogEngineerFeeEtailBinding dialogEngineerFeeEtailBinding = feeDetailDialog.get_binding();
                    TextView textView = dialogEngineerFeeEtailBinding != null ? dialogEngineerFeeEtailBinding.monthLbl : null;
                    if (textView == null) {
                        return;
                    }
                    ArrayList<FeeEngineer> fees3 = data.getFees();
                    Integer pos4 = feeDetailDialog.getPos();
                    Intrinsics.checkNotNull(pos4);
                    textView.setText(fees3.get(pos4.intValue()).getInstallment_name());
                }
            }
        }));
    }

    private final void listenResponse() {
        getFeeDetailViewModelViewModel().getResponse().observe(getViewLifecycleOwner(), new FeeDetailDialog$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends FeeEngineerResponse>, Unit>() { // from class: in.etuwa.app.ui.feenewengineer.payment.dialog.FeeDetailDialog.listenResponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.feenewengineer.payment.dialog.FeeDetailDialog$listenResponse$1$WhenMappings */
            /* JADX INFO: compiled from: FeeDetailDialog.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Resource<? extends FeeEngineerResponse> resource) {
                invoke2((Resource<FeeEngineerResponse>) resource);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Resource<FeeEngineerResponse> resource) {
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        FeeDetailDialog.this.showProgress();
                        return;
                    } else if (i == 3) {
                        FeeDetailDialog.this.hideProgress();
                        return;
                    } else {
                        if (i != 4) {
                            return;
                        }
                        FeeDetailDialog.this.hideProgress();
                        return;
                    }
                }
                FeeDetailDialog.this.hideProgress();
                FeeEngineerResponse data = resource.getData();
                if (data != null) {
                    FeeDetailDialog feeDetailDialog = FeeDetailDialog.this;
                    FeeDetailAdapter adapter = feeDetailDialog.getAdapter();
                    ArrayList<FeeEngineer> fees = data.getFees();
                    Integer pos = feeDetailDialog.getPos();
                    FeeEngineer feeEngineer = (FeeEngineer) CollectionsKt.getOrNull(fees, pos != null ? pos.intValue() : 0);
                    ArrayList<FeeEngineerInstallment> installments = feeEngineer != null ? feeEngineer.getInstallments() : null;
                    if (installments == null) {
                        installments = CollectionsKt.emptyList();
                    }
                    ArrayList<FeeEngineerInstallment> arrayList = new ArrayList<>((Collection<? extends FeeEngineerInstallment>) installments);
                    Integer pos2 = feeDetailDialog.getPos();
                    adapter.addItems(arrayList, Integer.valueOf(pos2 != null ? pos2.intValue() : 0), feeDetailDialog.getPreference().getBaseUrl());
                    System.out.println((Object) "=======testing========");
                    ArrayList<FeeEngineer> fees2 = data.getFees();
                    Integer pos3 = feeDetailDialog.getPos();
                    Intrinsics.checkNotNull(pos3);
                    System.out.println(fees2.get(pos3.intValue()));
                    DialogEngineerFeeEtailBinding dialogEngineerFeeEtailBinding = feeDetailDialog.get_binding();
                    TextView textView = dialogEngineerFeeEtailBinding != null ? dialogEngineerFeeEtailBinding.monthLbl : null;
                    if (textView == null) {
                        return;
                    }
                    ArrayList<FeeEngineer> fees3 = data.getFees();
                    Integer pos4 = feeDetailDialog.getPos();
                    Intrinsics.checkNotNull(pos4);
                    textView.setText(fees3.get(pos4.intValue()).getInstallment_name());
                }
            }
        }));
    }

    private final void listenKmeaResponse() {
        getFeeDetailViewModelViewModel().getKmeaResponse().observe(getViewLifecycleOwner(), new FeeDetailDialog$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends FeeEngineerResponse>, Unit>() { // from class: in.etuwa.app.ui.feenewengineer.payment.dialog.FeeDetailDialog.listenKmeaResponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.feenewengineer.payment.dialog.FeeDetailDialog$listenKmeaResponse$1$WhenMappings */
            /* JADX INFO: compiled from: FeeDetailDialog.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Resource<? extends FeeEngineerResponse> resource) {
                invoke2((Resource<FeeEngineerResponse>) resource);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Resource<FeeEngineerResponse> resource) {
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        FeeDetailDialog.this.showProgress();
                        return;
                    } else if (i == 3) {
                        FeeDetailDialog.this.hideProgress();
                        return;
                    } else {
                        if (i != 4) {
                            return;
                        }
                        FeeDetailDialog.this.hideProgress();
                        return;
                    }
                }
                FeeDetailDialog.this.hideProgress();
                FeeEngineerResponse data = resource.getData();
                if (data != null) {
                    FeeDetailDialog feeDetailDialog = FeeDetailDialog.this;
                    FeeDetailAdapter adapter = feeDetailDialog.getAdapter();
                    ArrayList<FeeEngineer> fees = data.getFees();
                    Integer pos = feeDetailDialog.getPos();
                    FeeEngineer feeEngineer = (FeeEngineer) CollectionsKt.getOrNull(fees, pos != null ? pos.intValue() : 0);
                    ArrayList<FeeEngineerInstallment> installments = feeEngineer != null ? feeEngineer.getInstallments() : null;
                    if (installments == null) {
                        installments = CollectionsKt.emptyList();
                    }
                    ArrayList<FeeEngineerInstallment> arrayList = new ArrayList<>((Collection<? extends FeeEngineerInstallment>) installments);
                    Integer pos2 = feeDetailDialog.getPos();
                    adapter.addItems(arrayList, Integer.valueOf(pos2 != null ? pos2.intValue() : 0), feeDetailDialog.getPreference().getBaseUrl());
                    System.out.println((Object) "=======testing========");
                    ArrayList<FeeEngineer> fees2 = data.getFees();
                    Integer pos3 = feeDetailDialog.getPos();
                    Intrinsics.checkNotNull(pos3);
                    System.out.println(fees2.get(pos3.intValue()));
                    DialogEngineerFeeEtailBinding dialogEngineerFeeEtailBinding = feeDetailDialog.get_binding();
                    TextView textView = dialogEngineerFeeEtailBinding != null ? dialogEngineerFeeEtailBinding.monthLbl : null;
                    if (textView == null) {
                        return;
                    }
                    ArrayList<FeeEngineer> fees3 = data.getFees();
                    Integer pos4 = feeDetailDialog.getPos();
                    Intrinsics.checkNotNull(pos4);
                    textView.setText(fees3.get(pos4.intValue()).getInstallment_name());
                }
            }
        }));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    public final void setCallBack(FeeEngineerFragment context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.listener = context;
    }

    public final void setMedicalCallBack(FeeMedicalFragment context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.listener = context;
    }
}