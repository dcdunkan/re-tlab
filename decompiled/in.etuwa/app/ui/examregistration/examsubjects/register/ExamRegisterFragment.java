package in.etuwa.app.ui.examregistration.examsubjects.register;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.data.model.examregister.ExamCourse;
import in.etuwa.app.data.model.examregister.ExamCourseResponse;
import in.etuwa.app.data.model.examregister.ExamMessage;
import in.etuwa.app.data.model.examregister.ExamMessageResponse;
import in.etuwa.app.data.model.examregister.ExamPay;
import in.etuwa.app.data.model.examregister.ExamPayResponse;
import in.etuwa.app.data.model.examregister.ExamSettings;
import in.etuwa.app.data.model.examregister.ExamSettingsFlagsResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.FragmentExamRegistrationBinding;
import in.etuwa.app.helper.MainCallBackListener;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.ui.examregistration.examsubjects.detaildialog.ExamSubjectDetailDialog;
import in.etuwa.app.ui.examregistration.examsubjects.disclaimer.ExamDisclaimerDialog;
import in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialogKt;
import in.etuwa.app.ui.leave.student.StudentLeaveAdapter;
import in.etuwa.app.utils.RecycleExtKt;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: ExamRegisterFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ExamRegisterFragment extends BaseFragment implements ExamRegisterAdapter.CallBack, ExamSubjectDetailDialog.ExamDetailListner, ExamDisclaimerDialog.ExamDisclaimerListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentExamRegistrationBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private String admissionNo;
    private String batchId;
    private String category;

    /* JADX INFO: renamed from: examRegisterViewModel$delegate, reason: from kotlin metadata */
    private final Lazy examRegisterViewModel;
    private boolean flag;
    private String id;
    private boolean isDefCourseSelEnabled;
    private boolean isDisclaimerEnabled;
    private ArrayList<ExamCourse> list;
    private MainCallBackListener listener;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private List<String> selected;
    private double tot;
    private double total;
    private double totalSel;

    /* JADX INFO: compiled from: ExamRegisterFragment.kt */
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
    public static final ExamRegisterFragment newInstance(String str, String str2) {
        return INSTANCE.newInstance(str, str2);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public ExamRegisterFragment() {
        final ExamRegisterFragment examRegisterFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return examRegisterFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(examRegisterFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.examRegisterViewModel = FragmentViewModelLazyKt.createViewModelLazy(examRegisterFragment, Reflection.getOrCreateKotlinClass(ExamRegisterViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(ExamRegisterViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final ExamRegisterFragment examRegisterFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ExamRegisterAdapter>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ExamRegisterAdapter invoke() {
                ComponentCallbacks componentCallbacks = examRegisterFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ExamRegisterAdapter.class), b2, b3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = examRegisterFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b4, b5);
            }
        });
        this.selected = new ArrayList();
        this.list = new ArrayList<>();
        this.flag = true;
    }

    private final ExamRegisterViewModel getExamRegisterViewModel() {
        return (ExamRegisterViewModel) this.examRegisterViewModel.getValue();
    }

    private final ExamRegisterAdapter getAdapter() {
        return (ExamRegisterAdapter) this.adapter.getValue();
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final FragmentExamRegistrationBinding get_binding() {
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

    public final double getTot() {
        return this.tot;
    }

    public final void setTot(double d) {
        this.tot = d;
    }

    public final double getTotalSel() {
        return this.totalSel;
    }

    public final void setTotalSel(double d) {
        this.totalSel = d;
    }

    public final boolean getFlag() {
        return this.flag;
    }

    public final void setFlag(boolean z) {
        this.flag = z;
    }

    /* JADX INFO: compiled from: ExamRegisterFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\b"}, d2 = {"Lin/etuwa/app/ui/examregistration/examsubjects/register/ExamRegisterFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/examregistration/examsubjects/register/ExamRegisterFragment;", "id", "", "category", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ExamRegisterFragment newInstance(String id, String category) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(category, "category");
            ExamRegisterFragment examRegisterFragment = new ExamRegisterFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", id);
            bundle.putString("cat", category);
            examRegisterFragment.setArguments(bundle);
            return examRegisterFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.id = arguments.getString("id");
            this.category = arguments.getString("cat");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentExamRegistrationBinding.inflate(inflater, container, false);
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding = get_binding();
        if (fragmentExamRegistrationBinding != null) {
            fragmentExamRegistrationBinding.setExamRegisterViewModel(getExamRegisterViewModel());
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding2 = get_binding();
        if (fragmentExamRegistrationBinding2 != null) {
            fragmentExamRegistrationBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding3 = get_binding();
        if (fragmentExamRegistrationBinding3 != null) {
            return fragmentExamRegistrationBinding3.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setUp();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01da  */
    /* JADX WARN: Code duplicated, block: B:111:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:114:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:124:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ff  */
    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void setUp() {
        LinearLayout linearLayout;
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding;
        LinearLayout linearLayout2;
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding2;
        LinearLayout linearLayout3;
        TextView textView;
        TextView textView2;
        TextView textView3;
        CheckBox checkBox;
        TextView textView4;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle("Exam Registration");
        }
        hideBaseView();
        this.isDefCourseSelEnabled = false;
        this.isDisclaimerEnabled = false;
        this.flag = true;
        getAdapter().setSelectionLocked(false);
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding3 = get_binding();
        CheckBox checkBox2 = fragmentExamRegistrationBinding3 != null ? fragmentExamRegistrationBinding3.selectAllCheckBox : null;
        if (checkBox2 != null) {
            checkBox2.setEnabled(true);
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding4 = get_binding();
        CheckBox checkBox3 = fragmentExamRegistrationBinding4 != null ? fragmentExamRegistrationBinding4.selectAllCheckBox : null;
        if (checkBox3 != null) {
            checkBox3.setClickable(true);
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding5 = get_binding();
        CheckBox checkBox4 = fragmentExamRegistrationBinding5 != null ? fragmentExamRegistrationBinding5.selectAllCheckBox : null;
        if (checkBox4 != null) {
            checkBox4.setChecked(true);
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding6 = get_binding();
        TextView textView5 = fragmentExamRegistrationBinding6 != null ? fragmentExamRegistrationBinding6.selectTv : null;
        if (textView5 != null) {
            textView5.setEnabled(true);
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding7 = get_binding();
        RecyclerView recyclerView = fragmentExamRegistrationBinding7 != null ? fragmentExamRegistrationBinding7.rvExamSubject : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        getAdapter().setCallBack(this);
        listenResponse();
        listenSettingsResponse();
        ExamRegisterViewModel examRegisterViewModel = getExamRegisterViewModel();
        String str = this.id;
        Intrinsics.checkNotNull(str);
        examRegisterViewModel.getExamDetails(str);
        ExamRegisterViewModel examRegisterViewModel2 = getExamRegisterViewModel();
        String str2 = this.id;
        Intrinsics.checkNotNull(str2);
        examRegisterViewModel2.getExamSettingsFlags(str2);
        if (StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "sbce", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "mvjce", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "demo", false, 2, (Object) null)) {
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding8 = get_binding();
            TextView textView6 = fragmentExamRegistrationBinding8 != null ? fragmentExamRegistrationBinding8.registerBtn : null;
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
        }
        if (StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "vjec", false, 2, (Object) null)) {
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding9 = get_binding();
            LinearLayout linearLayout4 = fragmentExamRegistrationBinding9 != null ? fragmentExamRegistrationBinding9.registerLyt : null;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding10 = get_binding();
            LinearLayout linearLayout5 = fragmentExamRegistrationBinding10 != null ? fragmentExamRegistrationBinding10.payLaterLyt : null;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(8);
            }
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding11 = get_binding();
            linearLayout = fragmentExamRegistrationBinding11 != null ? fragmentExamRegistrationBinding11.payLyt : null;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        } else {
            String str3 = this.category;
            Intrinsics.checkNotNull(str3);
            String lowerCase = str3.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "pio", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "sbce", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "mvjce", false, 2, (Object) null)) {
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding12 = get_binding();
                LinearLayout linearLayout6 = fragmentExamRegistrationBinding12 != null ? fragmentExamRegistrationBinding12.registerLyt : null;
                if (linearLayout6 != null) {
                    linearLayout6.setVisibility(0);
                }
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding13 = get_binding();
                LinearLayout linearLayout7 = fragmentExamRegistrationBinding13 != null ? fragmentExamRegistrationBinding13.payLaterLyt : null;
                if (linearLayout7 != null) {
                    linearLayout7.setVisibility(8);
                }
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding14 = get_binding();
                linearLayout = fragmentExamRegistrationBinding14 != null ? fragmentExamRegistrationBinding14.payLyt : null;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
            } else {
                String str4 = this.category;
                Intrinsics.checkNotNull(str4);
                String lowerCase2 = str4.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "sc", false, 2, (Object) null)) {
                    fragmentExamRegistrationBinding = get_binding();
                    if (fragmentExamRegistrationBinding != null) {
                        linearLayout2 = fragmentExamRegistrationBinding.registerLyt;
                    } else {
                        linearLayout2 = null;
                    }
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(8);
                    }
                    fragmentExamRegistrationBinding2 = get_binding();
                    if (fragmentExamRegistrationBinding2 != null) {
                        linearLayout3 = fragmentExamRegistrationBinding2.payLaterLyt;
                    } else {
                        linearLayout3 = null;
                    }
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(0);
                    }
                    FragmentExamRegistrationBinding fragmentExamRegistrationBinding15 = get_binding();
                    if (fragmentExamRegistrationBinding15 != null) {
                    }
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                } else {
                    String str5 = this.category;
                    Intrinsics.checkNotNull(str5);
                    String lowerCase3 = str5.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) "st", false, 2, (Object) null)) {
                        fragmentExamRegistrationBinding = get_binding();
                        if (fragmentExamRegistrationBinding != null) {
                            linearLayout2 = fragmentExamRegistrationBinding.registerLyt;
                        } else {
                            linearLayout2 = null;
                        }
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                        fragmentExamRegistrationBinding2 = get_binding();
                        if (fragmentExamRegistrationBinding2 != null) {
                            linearLayout3 = fragmentExamRegistrationBinding2.payLaterLyt;
                        } else {
                            linearLayout3 = null;
                        }
                        if (linearLayout3 != null) {
                            linearLayout3.setVisibility(0);
                        }
                        FragmentExamRegistrationBinding fragmentExamRegistrationBinding16 = get_binding();
                        linearLayout = fragmentExamRegistrationBinding16 != null ? fragmentExamRegistrationBinding16.payLyt : null;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(8);
                        }
                    } else {
                        FragmentExamRegistrationBinding fragmentExamRegistrationBinding17 = get_binding();
                        LinearLayout linearLayout8 = fragmentExamRegistrationBinding17 != null ? fragmentExamRegistrationBinding17.registerLyt : null;
                        if (linearLayout8 != null) {
                            linearLayout8.setVisibility(8);
                        }
                        FragmentExamRegistrationBinding fragmentExamRegistrationBinding18 = get_binding();
                        LinearLayout linearLayout9 = fragmentExamRegistrationBinding18 != null ? fragmentExamRegistrationBinding18.payLaterLyt : null;
                        if (linearLayout9 != null) {
                            linearLayout9.setVisibility(8);
                        }
                        FragmentExamRegistrationBinding fragmentExamRegistrationBinding19 = get_binding();
                        linearLayout = fragmentExamRegistrationBinding19 != null ? fragmentExamRegistrationBinding19.payLyt : null;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(0);
                        }
                    }
                }
            }
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding20 = get_binding();
        if (fragmentExamRegistrationBinding20 != null && (textView4 = fragmentExamRegistrationBinding20.selectTv) != null) {
            textView4.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExamRegisterFragment.setUp$lambda$1(this.f$0, view);
                }
            });
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding21 = get_binding();
        if (fragmentExamRegistrationBinding21 != null && (checkBox = fragmentExamRegistrationBinding21.selectAllCheckBox) != null) {
            checkBox.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExamRegisterFragment.setUp$lambda$2(this.f$0, view);
                }
            });
        }
        final HashMap map = new HashMap();
        new HashMap();
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding22 = get_binding();
        if (fragmentExamRegistrationBinding22 != null && (textView3 = fragmentExamRegistrationBinding22.payNowBtn) != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExamRegisterFragment.setUp$lambda$3(this.f$0, map, view);
                }
            });
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding23 = get_binding();
        if (fragmentExamRegistrationBinding23 != null && (textView2 = fragmentExamRegistrationBinding23.payLaterBtn) != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExamRegisterFragment.setUp$lambda$4(this.f$0, map, view);
                }
            });
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding24 = get_binding();
        if (fragmentExamRegistrationBinding24 == null || (textView = fragmentExamRegistrationBinding24.registerBtn) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExamRegisterFragment.setUp$lambda$5(this.f$0, map, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(ExamRegisterFragment this$0, View view) {
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding;
        CheckBox checkBox;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isDefCourseSelEnabled || (fragmentExamRegistrationBinding = this$0.get_binding()) == null || (checkBox = fragmentExamRegistrationBinding.selectAllCheckBox) == null) {
            return;
        }
        checkBox.performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$2(ExamRegisterFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isDefCourseSelEnabled) {
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding = this$0.get_binding();
            CheckBox checkBox = fragmentExamRegistrationBinding != null ? fragmentExamRegistrationBinding.selectAllCheckBox : null;
            if (checkBox == null) {
                return;
            }
            checkBox.setChecked(true);
            return;
        }
        if (this$0.flag) {
            this$0.flag = false;
            this$0.getAdapter().selectAll(this$0.flag);
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding2 = this$0.get_binding();
            TextView textView = fragmentExamRegistrationBinding2 != null ? fragmentExamRegistrationBinding2.registerBtn : null;
            if (textView != null) {
                textView.setVisibility(8);
            }
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding3 = this$0.get_binding();
            TextView textView2 = fragmentExamRegistrationBinding3 != null ? fragmentExamRegistrationBinding3.payLaterBtn : null;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding4 = this$0.get_binding();
            TextView textView3 = fragmentExamRegistrationBinding4 != null ? fragmentExamRegistrationBinding4.payNowBtn : null;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding5 = this$0.get_binding();
            TextView textView4 = fragmentExamRegistrationBinding5 != null ? fragmentExamRegistrationBinding5.tvHostelTotal : null;
            if (textView4 == null) {
                return;
            }
            textView4.setText(IdManager.DEFAULT_VERSION_NAME);
            return;
        }
        this$0.flag = true;
        this$0.getAdapter().selectAll(this$0.flag);
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding6 = this$0.get_binding();
        TextView textView5 = fragmentExamRegistrationBinding6 != null ? fragmentExamRegistrationBinding6.registerBtn : null;
        if (textView5 != null) {
            textView5.setVisibility(0);
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding7 = this$0.get_binding();
        TextView textView6 = fragmentExamRegistrationBinding7 != null ? fragmentExamRegistrationBinding7.payLaterBtn : null;
        if (textView6 != null) {
            textView6.setVisibility(0);
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding8 = this$0.get_binding();
        TextView textView7 = fragmentExamRegistrationBinding8 != null ? fragmentExamRegistrationBinding8.payNowBtn : null;
        if (textView7 != null) {
            textView7.setVisibility(0);
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding9 = this$0.get_binding();
        TextView textView8 = fragmentExamRegistrationBinding9 != null ? fragmentExamRegistrationBinding9.tvHostelTotal : null;
        if (textView8 == null) {
            return;
        }
        textView8.setText(String.valueOf(this$0.totalSel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$3(ExamRegisterFragment this$0, HashMap examFeeReceipt, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(examFeeReceipt, "$examFeeReceipt");
        new ArrayList();
        ArrayList<ExamCourse> items = this$0.getAdapter().getItems();
        HashMap map = examFeeReceipt;
        String str = this$0.id;
        Intrinsics.checkNotNull(str);
        map.put("id", str);
        String str2 = this$0.admissionNo;
        Intrinsics.checkNotNull(str2);
        map.put("admission_no", str2);
        String str3 = this$0.batchId;
        Intrinsics.checkNotNull(str3);
        map.put("batch_id", str3);
        map.put("Payment", StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
        this$0.selected.size();
        System.out.println(this$0.selected);
        System.out.println(items);
        int size = items.size();
        for (int i = 0; i < size; i++) {
            System.out.println(items.get(i).is_selected());
            if (items.get(i).is_selected()) {
                System.out.println();
                map.put("feehead_id[" + items.get(i).getFeehead_id() + "]", items.get(i).getFeehead_id());
            }
        }
        System.out.println(examFeeReceipt);
        this$0.getExamRegisterViewModel().getExamPay(map);
        this$0.listenPayResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$4(ExamRegisterFragment this$0, HashMap examFeeReceipt, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(examFeeReceipt, "$examFeeReceipt");
        new ArrayList();
        ArrayList<ExamCourse> items = this$0.getAdapter().getItems();
        HashMap map = examFeeReceipt;
        String str = this$0.id;
        Intrinsics.checkNotNull(str);
        map.put("id", str);
        String str2 = this$0.admissionNo;
        Intrinsics.checkNotNull(str2);
        map.put("admission_no", str2);
        String str3 = this$0.batchId;
        Intrinsics.checkNotNull(str3);
        map.put("batch_id", str3);
        map.put("PayLater", StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
        this$0.selected.size();
        System.out.println(this$0.selected);
        int size = items.size();
        for (int i = 0; i < size; i++) {
            if (items.get(i).is_selected()) {
                map.put("feehead_id[" + items.get(i).getFeehead_id() + "]", items.get(i).getFeehead_id());
            }
        }
        System.out.println(examFeeReceipt);
        this$0.getExamRegisterViewModel().getScStPay(map);
        this$0.listenScStPayResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$5(ExamRegisterFragment this$0, HashMap examFeeReceipt, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(examFeeReceipt, "$examFeeReceipt");
        new ArrayList();
        ArrayList<ExamCourse> items = this$0.getAdapter().getItems();
        HashMap map = examFeeReceipt;
        String str = this$0.id;
        Intrinsics.checkNotNull(str);
        map.put("id", str);
        String str2 = this$0.admissionNo;
        Intrinsics.checkNotNull(str2);
        map.put("admission_no", str2);
        String str3 = this$0.batchId;
        Intrinsics.checkNotNull(str3);
        map.put("batch_id", str3);
        map.put("RegisterExam", StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
        this$0.selected.size();
        System.out.println(this$0.selected);
        int size = items.size();
        for (int i = 0; i < size; i++) {
            if (items.get(i).is_selected()) {
                map.put("feehead_id[" + items.get(i).getFeehead_id() + "]", items.get(i).getFeehead_id());
            }
        }
        this$0.getExamRegisterViewModel().getPioPay(map);
        this$0.listenPioPayResponse();
    }

    private final void listenResponse() {
        getExamRegisterViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ExamRegisterFragment.listenResponse$lambda$7(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$7(ExamRegisterFragment this$0, Resource resource) {
        RecyclerView rvExamSubject;
        Double doubleOrNull;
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
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding = this$0.get_binding();
            if (fragmentExamRegistrationBinding == null || (recyclerView = fragmentExamRegistrationBinding.rvExamSubject) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(recyclerView, message);
            return;
        }
        this$0.hideProgress();
        ExamCourseResponse examCourseResponse = (ExamCourseResponse) resource.getData();
        if (examCourseResponse != null) {
            this$0.showBaseView();
            if (examCourseResponse.getLogin()) {
                this$0.list = examCourseResponse.getCourse();
                this$0.batchId = examCourseResponse.getBatch_id();
                this$0.admissionNo = examCourseResponse.getAdmission_no();
                this$0.getAdapter().addItems(examCourseResponse.getCourse(), this$0.getPreference().getBaseUrl());
                int size = examCourseResponse.getCourse().size();
                double dDoubleValue = 0.0d;
                for (int i2 = 0; i2 < size; i2++) {
                    String amount = examCourseResponse.getCourse().get(i2).getAmount();
                    dDoubleValue += (amount == null || (doubleOrNull = StringsKt.toDoubleOrNull(amount)) == null) ? 0.0d : doubleOrNull.doubleValue();
                }
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding2 = this$0.get_binding();
                TextView textView = fragmentExamRegistrationBinding2 != null ? fragmentExamRegistrationBinding2.tvHostelTotal : null;
                if (textView != null) {
                    textView.setText(String.valueOf(dDoubleValue));
                }
                this$0.total = dDoubleValue;
                this$0.totalSel = dDoubleValue;
                this$0.tot = dDoubleValue;
                this$0.flag = true;
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding3 = this$0.get_binding();
                CheckBox checkBox = fragmentExamRegistrationBinding3 != null ? fragmentExamRegistrationBinding3.selectAllCheckBox : null;
                if (checkBox != null) {
                    checkBox.setChecked(true);
                }
                if (dDoubleValue > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    FragmentExamRegistrationBinding fragmentExamRegistrationBinding4 = this$0.get_binding();
                    TextView textView2 = fragmentExamRegistrationBinding4 != null ? fragmentExamRegistrationBinding4.payNowBtn : null;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                } else {
                    FragmentExamRegistrationBinding fragmentExamRegistrationBinding5 = this$0.get_binding();
                    TextView textView3 = fragmentExamRegistrationBinding5 != null ? fragmentExamRegistrationBinding5.payNowBtn : null;
                    if (textView3 != null) {
                        textView3.setVisibility(8);
                    }
                }
                if (this$0.isDefCourseSelEnabled) {
                    this$0.applySettingsFlags();
                    return;
                }
                this$0.getAdapter().setSelectionLocked(false);
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding6 = this$0.get_binding();
                CheckBox checkBox2 = fragmentExamRegistrationBinding6 != null ? fragmentExamRegistrationBinding6.selectAllCheckBox : null;
                if (checkBox2 != null) {
                    checkBox2.setEnabled(true);
                }
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding7 = this$0.get_binding();
                CheckBox checkBox3 = fragmentExamRegistrationBinding7 != null ? fragmentExamRegistrationBinding7.selectAllCheckBox : null;
                if (checkBox3 != null) {
                    checkBox3.setClickable(true);
                }
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding8 = this$0.get_binding();
                TextView textView4 = fragmentExamRegistrationBinding8 != null ? fragmentExamRegistrationBinding8.selectTv : null;
                if (textView4 == null) {
                    return;
                }
                textView4.setEnabled(true);
                return;
            }
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding9 = this$0.get_binding();
            if (fragmentExamRegistrationBinding9 == null || (rvExamSubject = fragmentExamRegistrationBinding9.rvExamSubject) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(rvExamSubject, "rvExamSubject");
            ToastExtKt.showErrorToast(rvExamSubject, "netwok error");
        }
    }

    private final void listenSettingsResponse() {
        getExamRegisterViewModel().getSettingsFlagsResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ExamRegisterFragment.listenSettingsResponse$lambda$9(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenSettingsResponse$lambda$9(ExamRegisterFragment this$0, Resource resource) {
        ExamSettingsFlagsResponse examSettingsFlagsResponse;
        ExamSettings settings;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()] != 1 || (examSettingsFlagsResponse = (ExamSettingsFlagsResponse) resource.getData()) == null || (settings = examSettingsFlagsResponse.getSettings()) == null) {
            return;
        }
        this$0.isDisclaimerEnabled = settings.is_disclaimer_enabled();
        boolean zIs_def_course_sel_enabled = settings.is_def_course_sel_enabled();
        this$0.isDefCourseSelEnabled = zIs_def_course_sel_enabled;
        if (zIs_def_course_sel_enabled) {
            this$0.applySettingsFlags();
            return;
        }
        this$0.getAdapter().setSelectionLocked(false);
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding = this$0.get_binding();
        CheckBox checkBox = fragmentExamRegistrationBinding != null ? fragmentExamRegistrationBinding.selectAllCheckBox : null;
        if (checkBox != null) {
            checkBox.setEnabled(true);
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding2 = this$0.get_binding();
        CheckBox checkBox2 = fragmentExamRegistrationBinding2 != null ? fragmentExamRegistrationBinding2.selectAllCheckBox : null;
        if (checkBox2 != null) {
            checkBox2.setClickable(true);
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding3 = this$0.get_binding();
        TextView textView = fragmentExamRegistrationBinding3 != null ? fragmentExamRegistrationBinding3.selectTv : null;
        if (textView == null) {
            return;
        }
        textView.setEnabled(true);
    }

    private final void applySettingsFlags() {
        this.flag = true;
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding = get_binding();
        CheckBox checkBox = fragmentExamRegistrationBinding != null ? fragmentExamRegistrationBinding.selectAllCheckBox : null;
        if (checkBox != null) {
            checkBox.setChecked(true);
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding2 = get_binding();
        CheckBox checkBox2 = fragmentExamRegistrationBinding2 != null ? fragmentExamRegistrationBinding2.selectAllCheckBox : null;
        if (checkBox2 != null) {
            checkBox2.setEnabled(false);
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding3 = get_binding();
        CheckBox checkBox3 = fragmentExamRegistrationBinding3 != null ? fragmentExamRegistrationBinding3.selectAllCheckBox : null;
        if (checkBox3 != null) {
            checkBox3.setClickable(false);
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding4 = get_binding();
        TextView textView = fragmentExamRegistrationBinding4 != null ? fragmentExamRegistrationBinding4.selectTv : null;
        if (textView != null) {
            textView.setEnabled(false);
        }
        getAdapter().setSelectionLocked(true);
    }

    private final void listenPayResponse() {
        getExamRegisterViewModel().getPayResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ExamRegisterFragment.listenPayResponse$lambda$16(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenPayResponse$lambda$16(ExamRegisterFragment this$0, Resource resource) {
        ArrayList<ExamPay> arrayList;
        Double dValueOf;
        double dDoubleValue;
        TextView textView;
        CharSequence text;
        String string;
        Double doubleOrNull;
        double dDoubleValue2;
        double dDoubleValue3;
        String fixed_amount;
        Double doubleOrNull2;
        String fineAmount;
        String string2;
        Double doubleOrNull3;
        RecyclerView rvExamSubject;
        RecyclerView rvExamSubject2;
        Double doubleOrNull4;
        ExamPay examPay;
        String totalAmount;
        Double doubleOrNull5;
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
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding = this$0.get_binding();
            if (fragmentExamRegistrationBinding == null || (recyclerView = fragmentExamRegistrationBinding.rvExamSubject) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(recyclerView, message);
            return;
        }
        this$0.hideProgress();
        ExamPayResponse examPayResponse = (ExamPayResponse) resource.getData();
        if (examPayResponse != null) {
            this$0.showBaseView();
            ArrayList<ExamPay> exam = examPayResponse.getExam();
            if (exam != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : exam) {
                    ExamPay examPay2 = (ExamPay) obj;
                    String head = examPay2.getHead();
                    if (!(head == null || StringsKt.isBlank(head)) || Intrinsics.areEqual(examPay2.getType(), "Fixed Head")) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = new ArrayList<>(arrayList2);
            } else {
                arrayList = null;
            }
            ArrayList<ExamPay> exam2 = examPayResponse.getExam();
            double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            if (exam2 != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : exam2) {
                    String course = ((ExamPay) obj2).getCourse();
                    if (!(course == null || StringsKt.isBlank(course))) {
                        arrayList3.add(obj2);
                    }
                }
                Iterator it = arrayList3.iterator();
                double dDoubleValue4 = 0.0d;
                while (it.hasNext()) {
                    String amount = ((ExamPay) it.next()).getAmount();
                    dDoubleValue4 += (amount == null || (doubleOrNull5 = StringsKt.toDoubleOrNull(amount)) == null) ? 0.0d : doubleOrNull5.doubleValue();
                }
                dValueOf = Double.valueOf(dDoubleValue4);
            } else {
                dValueOf = null;
            }
            if (dValueOf != null && dValueOf.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                dDoubleValue = dValueOf.doubleValue();
            } else {
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding2 = this$0.get_binding();
                dDoubleValue = (fragmentExamRegistrationBinding2 == null || (textView = fragmentExamRegistrationBinding2.tvHostelTotal) == null || (text = textView.getText()) == null || (string = text.toString()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(string)) == null) ? this$0.tot : doubleOrNull.doubleValue();
            }
            if (examPayResponse.is_registered()) {
                dDoubleValue2 = 0.0d;
                dDoubleValue3 = 0.0d;
            } else {
                ArrayList<ExamPay> exam3 = examPayResponse.getExam();
                ExamPay examPay3 = exam3 != null ? (ExamPay) CollectionsKt.firstOrNull((List) exam3) : null;
                dDoubleValue2 = (examPay3 == null || (fineAmount = examPay3.getFineAmount()) == null || (string2 = fineAmount.toString()) == null || (doubleOrNull3 = StringsKt.toDoubleOrNull(string2)) == null) ? 0.0d : doubleOrNull3.doubleValue();
                dDoubleValue3 = (examPay3 == null || (fixed_amount = examPay3.getFixed_amount()) == null || (doubleOrNull2 = StringsKt.toDoubleOrNull(fixed_amount)) == null) ? 0.0d : doubleOrNull2.doubleValue();
            }
            ArrayList<ExamPay> exam4 = examPayResponse.getExam();
            Double doubleOrNull6 = (exam4 == null || (examPay = (ExamPay) CollectionsKt.firstOrNull((List) exam4)) == null || (totalAmount = examPay.getTotalAmount()) == null) ? null : StringsKt.toDoubleOrNull(totalAmount);
            if (arrayList != null) {
                Iterator<T> it2 = arrayList.iterator();
                double dDoubleValue5 = 0.0d;
                while (it2.hasNext()) {
                    String amount2 = ((ExamPay) it2.next()).getAmount();
                    dDoubleValue5 += (amount2 == null || (doubleOrNull4 = StringsKt.toDoubleOrNull(amount2)) == null) ? 0.0d : doubleOrNull4.doubleValue();
                }
                d = dDoubleValue5;
            }
            double dDoubleValue6 = doubleOrNull6 != null ? doubleOrNull6.doubleValue() : d + dDoubleValue + dDoubleValue2 + dDoubleValue3;
            String url = examPayResponse.getUrl();
            if (examPayResponse.getLogin() && !Intrinsics.areEqual(examPayResponse.getError(), "Exam Registration is not enabled")) {
                System.out.println(dDoubleValue);
                System.out.println(dDoubleValue2);
                System.out.println(dDoubleValue3);
                System.out.println(dDoubleValue6);
                System.out.println((Object) url);
                FragmentManager childFragmentManager = this$0.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
                if (this$0.isDisclaimerEnabled) {
                    ExamDisclaimerDialog examDisclaimerDialogNewInstance = ExamDisclaimerDialog.INSTANCE.newInstance(String.valueOf(dDoubleValue), String.valueOf(dDoubleValue3), String.valueOf(dDoubleValue2), String.valueOf(dDoubleValue6), url, examPayResponse.getDisclaimer_text(), arrayList);
                    examDisclaimerDialogNewInstance.setDisclaimerListener(this$0);
                    examDisclaimerDialogNewInstance.show(childFragmentManager, (String) null);
                    return;
                } else {
                    ExamSubjectDetailDialog examSubjectDetailDialogNewInstance = ExamSubjectDetailDialog.INSTANCE.newInstance(String.valueOf(dDoubleValue), String.valueOf(dDoubleValue3), String.valueOf(dDoubleValue2), String.valueOf(dDoubleValue6), url, arrayList);
                    examSubjectDetailDialogNewInstance.setCallBack2(this$0);
                    examSubjectDetailDialogNewInstance.show(childFragmentManager, (String) null);
                    return;
                }
            }
            if (examPayResponse.getLogin() && Intrinsics.areEqual(examPayResponse.getError(), "Exam Registration is not enabled")) {
                System.out.println(dDoubleValue6);
                System.out.println(dDoubleValue2);
                System.out.println(dDoubleValue3);
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding3 = this$0.get_binding();
                if (fragmentExamRegistrationBinding3 == null || (rvExamSubject2 = fragmentExamRegistrationBinding3.rvExamSubject) == null) {
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(rvExamSubject2, "rvExamSubject");
                ToastExtKt.showErrorToast(rvExamSubject2, "Last Date for registration is over.");
                return;
            }
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding4 = this$0.get_binding();
            if (fragmentExamRegistrationBinding4 == null || (rvExamSubject = fragmentExamRegistrationBinding4.rvExamSubject) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(rvExamSubject, "rvExamSubject");
            ToastExtKt.showErrorToast(rvExamSubject, "netwok error");
        }
    }

    private final void listenPioPayResponse() {
        getExamRegisterViewModel().getPioPayResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ExamRegisterFragment.listenPioPayResponse$lambda$18(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenPioPayResponse$lambda$18(ExamRegisterFragment this$0, Resource resource) {
        double dDoubleValue;
        TextView textView;
        CharSequence text;
        String string;
        Double doubleOrNull;
        double d;
        String fixed_amount;
        Double doubleOrNull2;
        Object fineAmount;
        String string2;
        Double doubleOrNull3;
        RecyclerView rvExamSubject;
        RecyclerView rvExamSubject2;
        RecyclerView rvExamSubject3;
        ExamMessage examMessage;
        String totalAmount;
        Double doubleOrNull4;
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
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding = this$0.get_binding();
            if (fragmentExamRegistrationBinding == null || (recyclerView = fragmentExamRegistrationBinding.rvExamSubject) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(recyclerView, message);
            return;
        }
        this$0.hideProgress();
        ExamMessageResponse examMessageResponse = (ExamMessageResponse) resource.getData();
        if (examMessageResponse != null) {
            this$0.showBaseView();
            ArrayList<ExamMessage> exam = examMessageResponse.getExam();
            ArrayList<ExamMessage> arrayList = exam;
            boolean z = arrayList == null || arrayList.isEmpty();
            double dDoubleValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            if (!z) {
                Iterator<ExamMessage> it = exam.iterator();
                dDoubleValue = 0.0d;
                while (it.hasNext()) {
                    String amount = it.next().getAmount();
                    dDoubleValue += (amount == null || (doubleOrNull4 = StringsKt.toDoubleOrNull(amount)) == null) ? 0.0d : doubleOrNull4.doubleValue();
                }
            } else {
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding2 = this$0.get_binding();
                dDoubleValue = (fragmentExamRegistrationBinding2 == null || (textView = fragmentExamRegistrationBinding2.tvHostelTotal) == null || (text = textView.getText()) == null || (string = text.toString()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(string)) == null) ? this$0.tot : doubleOrNull.doubleValue();
            }
            Double doubleOrNull5 = null;
            if (examMessageResponse.is_registered()) {
                d = 0.0d;
            } else {
                ArrayList<ExamMessage> exam2 = examMessageResponse.getExam();
                ExamMessage examMessage2 = exam2 != null ? (ExamMessage) CollectionsKt.firstOrNull((List) exam2) : null;
                double dDoubleValue3 = (examMessage2 == null || (fineAmount = examMessage2.getFineAmount()) == null || (string2 = fineAmount.toString()) == null || (doubleOrNull3 = StringsKt.toDoubleOrNull(string2)) == null) ? 0.0d : doubleOrNull3.doubleValue();
                if (examMessage2 != null && (fixed_amount = examMessage2.getFixed_amount()) != null && (doubleOrNull2 = StringsKt.toDoubleOrNull(fixed_amount)) != null) {
                    dDoubleValue2 = doubleOrNull2.doubleValue();
                }
                double d2 = dDoubleValue2;
                dDoubleValue2 = dDoubleValue3;
                d = d2;
            }
            ArrayList<ExamMessage> exam3 = examMessageResponse.getExam();
            if (exam3 != null && (examMessage = (ExamMessage) CollectionsKt.firstOrNull((List) exam3)) != null && (totalAmount = examMessage.getTotalAmount()) != null) {
                doubleOrNull5 = StringsKt.toDoubleOrNull(totalAmount);
            }
            double dDoubleValue4 = doubleOrNull5 != null ? doubleOrNull5.doubleValue() : dDoubleValue + dDoubleValue2 + d;
            if (examMessageResponse.getLogin() && !Intrinsics.areEqual(examMessageResponse.getError(), "Exam Registration is not enabled") && examMessageResponse.getSuccess()) {
                System.out.println(dDoubleValue);
                System.out.println(dDoubleValue2);
                System.out.println(d);
                System.out.println(dDoubleValue4);
                System.out.println((Object) "");
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding3 = this$0.get_binding();
                if (fragmentExamRegistrationBinding3 != null && (rvExamSubject3 = fragmentExamRegistrationBinding3.rvExamSubject) != null) {
                    Intrinsics.checkNotNullExpressionValue(rvExamSubject3, "rvExamSubject");
                    ToastExtKt.showSuccessToast(rvExamSubject3, examMessageResponse.getMessage());
                }
                MainCallBackListener mainCallBackListener = this$0.listener;
                if (mainCallBackListener != null) {
                    String str = this$0.id;
                    Intrinsics.checkNotNull(str);
                    mainCallBackListener.showExamRegFragment(str);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(examMessageResponse.getError(), "Exam Registration is not enabled")) {
                System.out.println(dDoubleValue4);
                System.out.println(dDoubleValue2);
                System.out.println(d);
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding4 = this$0.get_binding();
                if (fragmentExamRegistrationBinding4 == null || (rvExamSubject2 = fragmentExamRegistrationBinding4.rvExamSubject) == null) {
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(rvExamSubject2, "rvExamSubject");
                ToastExtKt.showErrorToast(rvExamSubject2, "Last Date for registration is over.");
                return;
            }
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding5 = this$0.get_binding();
            if (fragmentExamRegistrationBinding5 == null || (rvExamSubject = fragmentExamRegistrationBinding5.rvExamSubject) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(rvExamSubject, "rvExamSubject");
            ToastExtKt.showErrorToast(rvExamSubject, "netwok error");
        }
    }

    private final void listenScStPayResponse() {
        getExamRegisterViewModel().getScStPayResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ExamRegisterFragment.listenScStPayResponse$lambda$20(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenScStPayResponse$lambda$20(ExamRegisterFragment this$0, Resource resource) {
        double dDoubleValue;
        TextView textView;
        CharSequence text;
        String string;
        Double doubleOrNull;
        double d;
        String fixed_amount;
        Double doubleOrNull2;
        Object fineAmount;
        String string2;
        Double doubleOrNull3;
        RecyclerView rvExamSubject;
        RecyclerView rvExamSubject2;
        RecyclerView rvExamSubject3;
        ExamMessage examMessage;
        String totalAmount;
        Double doubleOrNull4;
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
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding = this$0.get_binding();
            if (fragmentExamRegistrationBinding == null || (recyclerView = fragmentExamRegistrationBinding.rvExamSubject) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(recyclerView, message);
            return;
        }
        this$0.hideProgress();
        ExamMessageResponse examMessageResponse = (ExamMessageResponse) resource.getData();
        if (examMessageResponse != null) {
            this$0.showBaseView();
            ArrayList<ExamMessage> exam = examMessageResponse.getExam();
            ArrayList<ExamMessage> arrayList = exam;
            boolean z = arrayList == null || arrayList.isEmpty();
            double dDoubleValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            if (!z) {
                Iterator<ExamMessage> it = exam.iterator();
                dDoubleValue = 0.0d;
                while (it.hasNext()) {
                    String amount = it.next().getAmount();
                    dDoubleValue += (amount == null || (doubleOrNull4 = StringsKt.toDoubleOrNull(amount)) == null) ? 0.0d : doubleOrNull4.doubleValue();
                }
            } else {
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding2 = this$0.get_binding();
                dDoubleValue = (fragmentExamRegistrationBinding2 == null || (textView = fragmentExamRegistrationBinding2.tvHostelTotal) == null || (text = textView.getText()) == null || (string = text.toString()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(string)) == null) ? this$0.tot : doubleOrNull.doubleValue();
            }
            Double doubleOrNull5 = null;
            if (examMessageResponse.is_registered()) {
                d = 0.0d;
            } else {
                ArrayList<ExamMessage> exam2 = examMessageResponse.getExam();
                ExamMessage examMessage2 = exam2 != null ? (ExamMessage) CollectionsKt.firstOrNull((List) exam2) : null;
                double dDoubleValue3 = (examMessage2 == null || (fineAmount = examMessage2.getFineAmount()) == null || (string2 = fineAmount.toString()) == null || (doubleOrNull3 = StringsKt.toDoubleOrNull(string2)) == null) ? 0.0d : doubleOrNull3.doubleValue();
                if (examMessage2 != null && (fixed_amount = examMessage2.getFixed_amount()) != null && (doubleOrNull2 = StringsKt.toDoubleOrNull(fixed_amount)) != null) {
                    dDoubleValue2 = doubleOrNull2.doubleValue();
                }
                double d2 = dDoubleValue2;
                dDoubleValue2 = dDoubleValue3;
                d = d2;
            }
            ArrayList<ExamMessage> exam3 = examMessageResponse.getExam();
            if (exam3 != null && (examMessage = (ExamMessage) CollectionsKt.firstOrNull((List) exam3)) != null && (totalAmount = examMessage.getTotalAmount()) != null) {
                doubleOrNull5 = StringsKt.toDoubleOrNull(totalAmount);
            }
            double dDoubleValue4 = doubleOrNull5 != null ? doubleOrNull5.doubleValue() : dDoubleValue + dDoubleValue2 + d;
            if (examMessageResponse.getLogin() && !Intrinsics.areEqual(examMessageResponse.getError(), "Exam Registration is not enabled") && examMessageResponse.getSuccess()) {
                System.out.println(dDoubleValue);
                System.out.println(dDoubleValue2);
                System.out.println(d);
                System.out.println(dDoubleValue4);
                System.out.println((Object) "");
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding3 = this$0.get_binding();
                if (fragmentExamRegistrationBinding3 == null || (rvExamSubject3 = fragmentExamRegistrationBinding3.rvExamSubject) == null) {
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(rvExamSubject3, "rvExamSubject");
                ToastExtKt.showSuccessToast(rvExamSubject3, examMessageResponse.getMessage());
                return;
            }
            if (Intrinsics.areEqual(examMessageResponse.getError(), "Exam Registration is not enabled")) {
                System.out.println(dDoubleValue4);
                System.out.println(dDoubleValue2);
                System.out.println(d);
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding4 = this$0.get_binding();
                if (fragmentExamRegistrationBinding4 == null || (rvExamSubject2 = fragmentExamRegistrationBinding4.rvExamSubject) == null) {
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(rvExamSubject2, "rvExamSubject");
                ToastExtKt.showErrorToast(rvExamSubject2, "Last Date for registration is over.");
                return;
            }
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding5 = this$0.get_binding();
            if (fragmentExamRegistrationBinding5 == null || (rvExamSubject = fragmentExamRegistrationBinding5.rvExamSubject) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(rvExamSubject, "rvExamSubject");
            ToastExtKt.showErrorToast(rvExamSubject, "netwok error");
        }
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding = get_binding();
        if (fragmentExamRegistrationBinding == null || (recyclerView = fragmentExamRegistrationBinding.rvExamSubject) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding = get_binding();
        if (fragmentExamRegistrationBinding == null || (recyclerView = fragmentExamRegistrationBinding.rvExamSubject) == null) {
            return;
        }
        RecycleExtKt.hide(recyclerView);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    @Override // in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterAdapter.CallBack
    public void updateSelected(List<String> sel, List<String> total) {
        boolean z;
        boolean z2;
        CheckBox checkBox;
        Double doubleOrNull;
        Intrinsics.checkNotNullParameter(sel, "sel");
        Intrinsics.checkNotNullParameter(total, "total");
        total.size();
        this.tot = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        new ArrayList();
        ArrayList<ExamCourse> items = getAdapter().getItems();
        int size = items.size();
        for (int i = 0; i < size; i++) {
            if (items.get(i).is_selected()) {
                double d = this.tot;
                String amount = items.get(i).getAmount();
                this.tot = d + ((amount == null || (doubleOrNull = StringsKt.toDoubleOrNull(amount)) == null) ? 0.0d : doubleOrNull.doubleValue());
            }
        }
        this.selected = sel;
        System.out.println(sel);
        this.total = this.tot;
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding = get_binding();
        TextView textView = fragmentExamRegistrationBinding != null ? fragmentExamRegistrationBinding.tvHostelTotal : null;
        if (textView != null) {
            textView.setText(String.valueOf(this.tot));
        }
        int size2 = items.size() - 1;
        if (size2 >= 0) {
            int i2 = 0;
            z = false;
            z2 = true;
            while (true) {
                if (items.get(i2).is_selected()) {
                    z = true;
                } else {
                    z2 = false;
                }
                if (i2 == size2) {
                    break;
                } else {
                    i2++;
                }
            }
        } else {
            z = false;
            z2 = true;
        }
        if (this.tot <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            if (StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "sbce", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "mvjce", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "demo", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "vjec", false, 2, (Object) null)) {
                FragmentExamRegistrationBinding fragmentExamRegistrationBinding2 = get_binding();
                TextView textView2 = fragmentExamRegistrationBinding2 != null ? fragmentExamRegistrationBinding2.payNowBtn : null;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            }
        } else {
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding3 = get_binding();
            TextView textView3 = fragmentExamRegistrationBinding3 != null ? fragmentExamRegistrationBinding3.payNowBtn : null;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        }
        if (z) {
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding4 = get_binding();
            TextView textView4 = fragmentExamRegistrationBinding4 != null ? fragmentExamRegistrationBinding4.payNowBtn : null;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
        } else {
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding5 = get_binding();
            TextView textView5 = fragmentExamRegistrationBinding5 != null ? fragmentExamRegistrationBinding5.payNowBtn : null;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
        }
        if (z2) {
            this.flag = true;
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding6 = get_binding();
            checkBox = fragmentExamRegistrationBinding6 != null ? fragmentExamRegistrationBinding6.selectAllCheckBox : null;
            if (checkBox == null) {
                return;
            }
            checkBox.setChecked(true);
            return;
        }
        this.flag = false;
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding7 = get_binding();
        checkBox = fragmentExamRegistrationBinding7 != null ? fragmentExamRegistrationBinding7.selectAllCheckBox : null;
        if (checkBox == null) {
            return;
        }
        checkBox.setChecked(false);
    }

    @Override // in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterAdapter.CallBack
    public void updateSelected2(List<String> sel, List<String> total) {
        boolean z;
        TextView textView;
        Intrinsics.checkNotNullParameter(sel, "sel");
        Intrinsics.checkNotNullParameter(total, "total");
        new ArrayList();
        ArrayList<ExamCourse> items = getAdapter().getItems();
        this.selected = sel;
        int size = items.size() - 1;
        if (size >= 0) {
            int i = 0;
            z = false;
            while (true) {
                if (items.get(i).is_selected()) {
                    z = true;
                }
                if (i == size) {
                    break;
                } else {
                    i++;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            FragmentExamRegistrationBinding fragmentExamRegistrationBinding = get_binding();
            textView = fragmentExamRegistrationBinding != null ? fragmentExamRegistrationBinding.registerBtn : null;
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            return;
        }
        FragmentExamRegistrationBinding fragmentExamRegistrationBinding2 = get_binding();
        textView = fragmentExamRegistrationBinding2 != null ? fragmentExamRegistrationBinding2.registerBtn : null;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // in.etuwa.app.ui.examregistration.examsubjects.disclaimer.ExamDisclaimerDialog.ExamDisclaimerListener
    public void onDisclaimerAgreed(String amount, String fixedAmount, String fine, String total, String url, ArrayList<ExamPay> fixedHeads) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(fixedAmount, "fixedAmount");
        Intrinsics.checkNotNullParameter(fine, "fine");
        Intrinsics.checkNotNullParameter(total, "total");
        Intrinsics.checkNotNullParameter(url, "url");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        ExamSubjectDetailDialog examSubjectDetailDialogNewInstance = ExamSubjectDetailDialog.INSTANCE.newInstance(amount, fixedAmount, fine, total, url, fixedHeads);
        examSubjectDetailDialogNewInstance.setCallBack2(this);
        examSubjectDetailDialogNewInstance.show(childFragmentManager, (String) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof MainCallBackListener) {
            this.listener = (MainCallBackListener) context;
            return;
        }
        throw new RuntimeException(context + " must implement OnFragmentInteractionListener");
    }
}