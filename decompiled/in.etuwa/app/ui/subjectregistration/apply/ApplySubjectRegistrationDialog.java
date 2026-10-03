package in.etuwa.app.ui.subjectregistration.apply;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.DialogInterface;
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
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.data.model.Semester;
import in.etuwa.app.data.model.SuccessResponse;
import in.etuwa.app.data.model.subjectregistration.SubjectSpinnerResponse;
import in.etuwa.app.data.model.subjectregistration.ViewSubjectRegistrationResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.DialogApplySubjectRegistrationBinding;
import in.etuwa.app.helper.MainCallBackListener;
import in.etuwa.app.helper.SemesterSpinnerAdapter;
import in.etuwa.app.ui.base.BaseDialog;
import in.etuwa.app.ui.leave.student.StudentLeaveAdapter;
import in.etuwa.app.ui.subjectregistration.SubjectRegistrationFragment;
import in.etuwa.app.ui.subjectregistration.view.ViewSubjectRegistrationDialog;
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

/* JADX INFO: compiled from: ApplySubjectRegistrationDialog.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApplySubjectRegistrationDialog extends BaseDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private DialogApplySubjectRegistrationBinding _binding;
    private String additionalElective1;
    private String additionalElective2;
    private String additionalElective3;
    private String aec1;
    private String aec2;
    private String aec3;

    /* JADX INFO: renamed from: applySubjectRegistrationViewModel$delegate, reason: from kotlin metadata */
    private final Lazy applySubjectRegistrationViewModel;
    private String dsc1;
    private String dsc2;
    private String dsc3;
    private String elective1;
    private String elective2;
    private String elective3;
    private boolean flag;
    private boolean flagAdditionalElective1;
    private boolean flagAdditionalElective2;
    private boolean flagAdditionalElective3;
    private boolean flagAec1;
    private boolean flagAec2;
    private boolean flagAec3;
    private boolean flagDsc1;
    private boolean flagDsc2;
    private boolean flagDsc3;
    private boolean flagElective1;
    private boolean flagElective2;
    private boolean flagElective3;
    private boolean flagGlobalElective;
    private boolean flagHonour;
    private boolean flagMdc1;
    private boolean flagMdc2;
    private boolean flagMdc3;
    private boolean flagMinor;
    private boolean flagMinor2;
    private boolean flagMinor3;
    private String globalElective;
    private String honour;
    private String id;
    private RegisterListener listener;
    private MainCallBackListener listner2;
    private String mdc1;
    private String mdc2;
    private String mdc3;
    private String minor;
    private String minor2;
    private String minor3;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private String semId;

    /* JADX INFO: renamed from: spinnerAdapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerAdapter;

    /* JADX INFO: renamed from: spinnerAdditionalElective1Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerAdditionalElective1Adapter;

    /* JADX INFO: renamed from: spinnerAdditionalElective2Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerAdditionalElective2Adapter;

    /* JADX INFO: renamed from: spinnerAdditionalElective3Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerAdditionalElective3Adapter;

    /* JADX INFO: renamed from: spinnerAec1Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerAec1Adapter;

    /* JADX INFO: renamed from: spinnerAec2Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerAec2Adapter;

    /* JADX INFO: renamed from: spinnerAec3Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerAec3Adapter;

    /* JADX INFO: renamed from: spinnerDsc1Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerDsc1Adapter;

    /* JADX INFO: renamed from: spinnerDsc2Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerDsc2Adapter;

    /* JADX INFO: renamed from: spinnerDsc3Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerDsc3Adapter;

    /* JADX INFO: renamed from: spinnerElective1Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerElective1Adapter;

    /* JADX INFO: renamed from: spinnerElective2Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerElective2Adapter;

    /* JADX INFO: renamed from: spinnerElective3Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerElective3Adapter;

    /* JADX INFO: renamed from: spinnerGlobalElectiveAdapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerGlobalElectiveAdapter;

    /* JADX INFO: renamed from: spinnerHonourAdapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerHonourAdapter;

    /* JADX INFO: renamed from: spinnerMdc1Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerMdc1Adapter;

    /* JADX INFO: renamed from: spinnerMdc2Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerMdc2Adapter;

    /* JADX INFO: renamed from: spinnerMdc3Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerMdc3Adapter;

    /* JADX INFO: renamed from: spinnerMinor1Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerMinor1Adapter;

    /* JADX INFO: renamed from: spinnerMinor2Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerMinor2Adapter;

    /* JADX INFO: renamed from: spinnerMinor3Adapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerMinor3Adapter;

    /* JADX INFO: compiled from: ApplySubjectRegistrationDialog.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lin/etuwa/app/ui/subjectregistration/apply/ApplySubjectRegistrationDialog$RegisterListener;", "", "dismiss", "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface RegisterListener {
        void dismiss();
    }

    /* JADX INFO: compiled from: ApplySubjectRegistrationDialog.kt */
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
    public static final ApplySubjectRegistrationDialog newInstance(String str) {
        return INSTANCE.newInstance(str);
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void showProgress() {
    }

    public ApplySubjectRegistrationDialog() {
        final ApplySubjectRegistrationDialog applySubjectRegistrationDialog = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return applySubjectRegistrationDialog;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(applySubjectRegistrationDialog);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.applySubjectRegistrationViewModel = FragmentViewModelLazyKt.createViewModelLazy(applySubjectRegistrationDialog, Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b2, b3);
            }
        });
        final Function0<ParametersHolder> function1 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerAdapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        this.spinnerAdapter = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SemesterSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.helper.SemesterSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SemesterSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SemesterSpinnerAdapter.class), b4, function1);
            }
        });
        final Function0<ParametersHolder> function2 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerHonourAdapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode3 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b5 = 0 == true ? 1 : 0;
        this.spinnerHonourAdapter = LazyKt.lazy(lazyThreadSafetyMode3, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b5, function2);
            }
        });
        final Function0<ParametersHolder> function3 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerMinor1Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode4 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b6 = 0 == true ? 1 : 0;
        this.spinnerMinor1Adapter = LazyKt.lazy(lazyThreadSafetyMode4, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b6, function3);
            }
        });
        final Function0<ParametersHolder> function4 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerMinor2Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode5 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b7 = 0 == true ? 1 : 0;
        this.spinnerMinor2Adapter = LazyKt.lazy(lazyThreadSafetyMode5, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b7, function4);
            }
        });
        final Function0<ParametersHolder> function5 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerMinor3Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode6 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b8 = 0 == true ? 1 : 0;
        this.spinnerMinor3Adapter = LazyKt.lazy(lazyThreadSafetyMode6, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b8, function5);
            }
        });
        final Function0<ParametersHolder> function6 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerElective1Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode7 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b9 = 0 == true ? 1 : 0;
        this.spinnerElective1Adapter = LazyKt.lazy(lazyThreadSafetyMode7, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b9, function6);
            }
        });
        final Function0<ParametersHolder> function7 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerElective2Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode8 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b10 = 0 == true ? 1 : 0;
        this.spinnerElective2Adapter = LazyKt.lazy(lazyThreadSafetyMode8, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b10, function7);
            }
        });
        final Function0<ParametersHolder> function8 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerElective3Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode9 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b11 = 0 == true ? 1 : 0;
        this.spinnerElective3Adapter = LazyKt.lazy(lazyThreadSafetyMode9, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b11, function8);
            }
        });
        final Function0<ParametersHolder> function9 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerGlobalElectiveAdapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode10 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b12 = 0 == true ? 1 : 0;
        this.spinnerGlobalElectiveAdapter = LazyKt.lazy(lazyThreadSafetyMode10, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$10
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b12, function9);
            }
        });
        final Function0<ParametersHolder> function10 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerAdditionalElective1Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode11 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b13 = 0 == true ? 1 : 0;
        this.spinnerAdditionalElective1Adapter = LazyKt.lazy(lazyThreadSafetyMode11, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$11
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b13, function10);
            }
        });
        final Function0<ParametersHolder> function11 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerAdditionalElective2Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode12 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b14 = 0 == true ? 1 : 0;
        this.spinnerAdditionalElective2Adapter = LazyKt.lazy(lazyThreadSafetyMode12, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$12
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b14, function11);
            }
        });
        final Function0<ParametersHolder> function12 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerAdditionalElective3Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode13 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b15 = 0 == true ? 1 : 0;
        this.spinnerAdditionalElective3Adapter = LazyKt.lazy(lazyThreadSafetyMode13, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$13
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b15, function12);
            }
        });
        final Function0<ParametersHolder> function13 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerMdc1Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode14 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b16 = 0 == true ? 1 : 0;
        this.spinnerMdc1Adapter = LazyKt.lazy(lazyThreadSafetyMode14, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$14
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b16, function13);
            }
        });
        final Function0<ParametersHolder> function14 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerMdc2Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode15 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b17 = 0 == true ? 1 : 0;
        this.spinnerMdc2Adapter = LazyKt.lazy(lazyThreadSafetyMode15, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$15
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b17, function14);
            }
        });
        final Function0<ParametersHolder> function15 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerMdc3Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode16 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b18 = 0 == true ? 1 : 0;
        this.spinnerMdc3Adapter = LazyKt.lazy(lazyThreadSafetyMode16, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$16
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b18, function15);
            }
        });
        final Function0<ParametersHolder> function16 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerDsc1Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode17 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b19 = 0 == true ? 1 : 0;
        this.spinnerDsc1Adapter = LazyKt.lazy(lazyThreadSafetyMode17, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$17
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b19, function16);
            }
        });
        final Function0<ParametersHolder> function17 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerDsc2Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode18 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b20 = 0 == true ? 1 : 0;
        this.spinnerDsc2Adapter = LazyKt.lazy(lazyThreadSafetyMode18, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$18
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b20, function17);
            }
        });
        final Function0<ParametersHolder> function18 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerDsc3Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode19 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b21 = 0 == true ? 1 : 0;
        this.spinnerDsc3Adapter = LazyKt.lazy(lazyThreadSafetyMode19, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$19
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b21, function18);
            }
        });
        final Function0<ParametersHolder> function19 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerAec1Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode20 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b22 = 0 == true ? 1 : 0;
        this.spinnerAec1Adapter = LazyKt.lazy(lazyThreadSafetyMode20, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$20
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b22, function19);
            }
        });
        final Function0<ParametersHolder> function20 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerAec2Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode21 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b23 = 0 == true ? 1 : 0;
        this.spinnerAec2Adapter = LazyKt.lazy(lazyThreadSafetyMode21, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$21
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b23, function20);
            }
        });
        final Function0<ParametersHolder> function21 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$spinnerAec3Adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode22 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b24 = 0 == true ? 1 : 0;
        this.spinnerAec3Adapter = LazyKt.lazy(lazyThreadSafetyMode22, (Function0) new Function0<ApplySubjectRegistrationSpinnerAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$special$$inlined$inject$default$22
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ApplySubjectRegistrationSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = applySubjectRegistrationDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ApplySubjectRegistrationSpinnerAdapter.class), b24, function21);
            }
        });
        this.honour = "00000";
        this.minor = "00000";
        this.minor2 = "00000";
        this.minor3 = "00000";
        this.elective1 = "00000";
        this.elective2 = "00000";
        this.elective3 = "00000";
        this.globalElective = "00000";
        this.additionalElective1 = "00000";
        this.additionalElective2 = "00000";
        this.additionalElective3 = "00000";
        this.mdc1 = "00000";
        this.mdc2 = "00000";
        this.mdc3 = "00000";
        this.dsc1 = "00000";
        this.dsc2 = "00000";
        this.dsc3 = "00000";
        this.aec1 = "00000";
        this.aec2 = "00000";
        this.aec3 = "00000";
        this.semId = getPreference().getUserSemId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationViewModel getApplySubjectRegistrationViewModel() {
        return (ApplySubjectRegistrationViewModel) this.applySubjectRegistrationViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getBinding, reason: from getter */
    public final DialogApplySubjectRegistrationBinding get_binding() {
        return this._binding;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SemesterSpinnerAdapter getSpinnerAdapter() {
        return (SemesterSpinnerAdapter) this.spinnerAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerHonourAdapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerHonourAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerMinor1Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerMinor1Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerMinor2Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerMinor2Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerMinor3Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerMinor3Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerElective1Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerElective1Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerElective2Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerElective2Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerElective3Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerElective3Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerGlobalElectiveAdapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerGlobalElectiveAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerAdditionalElective1Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerAdditionalElective1Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerAdditionalElective2Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerAdditionalElective2Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerAdditionalElective3Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerAdditionalElective3Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerMdc1Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerMdc1Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerMdc2Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerMdc2Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerMdc3Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerMdc3Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerDsc1Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerDsc1Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerDsc2Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerDsc2Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerDsc3Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerDsc3Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerAec1Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerAec1Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerAec2Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerAec2Adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApplySubjectRegistrationSpinnerAdapter getSpinnerAec3Adapter() {
        return (ApplySubjectRegistrationSpinnerAdapter) this.spinnerAec3Adapter.getValue();
    }

    /* JADX INFO: compiled from: ApplySubjectRegistrationDialog.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lin/etuwa/app/ui/subjectregistration/apply/ApplySubjectRegistrationDialog$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/subjectregistration/apply/ApplySubjectRegistrationDialog;", "id", "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ApplySubjectRegistrationDialog newInstance(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            ApplySubjectRegistrationDialog applySubjectRegistrationDialog = new ApplySubjectRegistrationDialog();
            Bundle bundle = new Bundle();
            bundle.putString("id", id);
            applySubjectRegistrationDialog.setArguments(bundle);
            return applySubjectRegistrationDialog;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.id = arguments.getString("id");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DialogApplySubjectRegistrationBinding.inflate(inflater, container, false);
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding = get_binding();
        if (dialogApplySubjectRegistrationBinding != null) {
            dialogApplySubjectRegistrationBinding.setApplySubjectRegistrationViewModel(getApplySubjectRegistrationViewModel());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding2 = get_binding();
        if (dialogApplySubjectRegistrationBinding2 != null) {
            dialogApplySubjectRegistrationBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding3 = get_binding();
        if (dialogApplySubjectRegistrationBinding3 != null) {
            return dialogApplySubjectRegistrationBinding3.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setUp();
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void setUp() {
        TextView textView;
        if (!Intrinsics.areEqual(this.id, "")) {
            ApplySubjectRegistrationViewModel applySubjectRegistrationViewModel = getApplySubjectRegistrationViewModel();
            String str = this.id;
            Intrinsics.checkNotNull(str);
            applySubjectRegistrationViewModel.getData(str);
            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding = get_binding();
            TextView textView2 = dialogApplySubjectRegistrationBinding != null ? dialogApplySubjectRegistrationBinding.registerBtn : null;
            if (textView2 != null) {
                textView2.setText("Update");
            }
            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding2 = get_binding();
            LinearLayout linearLayout = dialogApplySubjectRegistrationBinding2 != null ? dialogApplySubjectRegistrationBinding2.semesterLyt : null;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding3 = get_binding();
            TextView textView3 = dialogApplySubjectRegistrationBinding3 != null ? dialogApplySubjectRegistrationBinding3.semesterTv : null;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        } else {
            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding4 = get_binding();
            TextView textView4 = dialogApplySubjectRegistrationBinding4 != null ? dialogApplySubjectRegistrationBinding4.registerBtn : null;
            if (textView4 != null) {
                textView4.setText("Register");
            }
            getApplySubjectRegistrationViewModel().getSemester();
            getApplySubjectRegistrationViewModel().getSpinnerData(getPreference().getUserSemId());
            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding5 = get_binding();
            LinearLayout linearLayout2 = dialogApplySubjectRegistrationBinding5 != null ? dialogApplySubjectRegistrationBinding5.semesterLyt : null;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding6 = get_binding();
            TextView textView5 = dialogApplySubjectRegistrationBinding6 != null ? dialogApplySubjectRegistrationBinding6.semesterTv : null;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding7 = get_binding();
        Spinner spinner = dialogApplySubjectRegistrationBinding7 != null ? dialogApplySubjectRegistrationBinding7.spinnerSemesterLastAttended : null;
        if (spinner != null) {
            spinner.setAdapter((SpinnerAdapter) getSpinnerAdapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding8 = get_binding();
        Spinner spinner2 = dialogApplySubjectRegistrationBinding8 != null ? dialogApplySubjectRegistrationBinding8.spinnerMinor : null;
        if (spinner2 != null) {
            spinner2.setAdapter((SpinnerAdapter) getSpinnerMinor1Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding9 = get_binding();
        Spinner spinner3 = dialogApplySubjectRegistrationBinding9 != null ? dialogApplySubjectRegistrationBinding9.spinnerMinor2 : null;
        if (spinner3 != null) {
            spinner3.setAdapter((SpinnerAdapter) getSpinnerMinor2Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding10 = get_binding();
        Spinner spinner4 = dialogApplySubjectRegistrationBinding10 != null ? dialogApplySubjectRegistrationBinding10.spinnerMinor3 : null;
        if (spinner4 != null) {
            spinner4.setAdapter((SpinnerAdapter) getSpinnerMinor3Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding11 = get_binding();
        Spinner spinner5 = dialogApplySubjectRegistrationBinding11 != null ? dialogApplySubjectRegistrationBinding11.spinnerHonour : null;
        if (spinner5 != null) {
            spinner5.setAdapter((SpinnerAdapter) getSpinnerHonourAdapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding12 = get_binding();
        Spinner spinner6 = dialogApplySubjectRegistrationBinding12 != null ? dialogApplySubjectRegistrationBinding12.spinnerElective1 : null;
        if (spinner6 != null) {
            spinner6.setAdapter((SpinnerAdapter) getSpinnerElective1Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding13 = get_binding();
        Spinner spinner7 = dialogApplySubjectRegistrationBinding13 != null ? dialogApplySubjectRegistrationBinding13.spinnerElective2 : null;
        if (spinner7 != null) {
            spinner7.setAdapter((SpinnerAdapter) getSpinnerElective2Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding14 = get_binding();
        Spinner spinner8 = dialogApplySubjectRegistrationBinding14 != null ? dialogApplySubjectRegistrationBinding14.spinnerElective3 : null;
        if (spinner8 != null) {
            spinner8.setAdapter((SpinnerAdapter) getSpinnerElective3Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding15 = get_binding();
        Spinner spinner9 = dialogApplySubjectRegistrationBinding15 != null ? dialogApplySubjectRegistrationBinding15.spinnerAdditionalElective1 : null;
        if (spinner9 != null) {
            spinner9.setAdapter((SpinnerAdapter) getSpinnerAdditionalElective1Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding16 = get_binding();
        Spinner spinner10 = dialogApplySubjectRegistrationBinding16 != null ? dialogApplySubjectRegistrationBinding16.spinnerAdditionalElective2 : null;
        if (spinner10 != null) {
            spinner10.setAdapter((SpinnerAdapter) getSpinnerAdditionalElective2Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding17 = get_binding();
        Spinner spinner11 = dialogApplySubjectRegistrationBinding17 != null ? dialogApplySubjectRegistrationBinding17.spinnerAdditionalElective3 : null;
        if (spinner11 != null) {
            spinner11.setAdapter((SpinnerAdapter) getSpinnerAdditionalElective3Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding18 = get_binding();
        Spinner spinner12 = dialogApplySubjectRegistrationBinding18 != null ? dialogApplySubjectRegistrationBinding18.spinnerGlobalElective : null;
        if (spinner12 != null) {
            spinner12.setAdapter((SpinnerAdapter) getSpinnerGlobalElectiveAdapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding19 = get_binding();
        Spinner spinner13 = dialogApplySubjectRegistrationBinding19 != null ? dialogApplySubjectRegistrationBinding19.spinnerMdc1 : null;
        if (spinner13 != null) {
            spinner13.setAdapter((SpinnerAdapter) getSpinnerMdc1Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding20 = get_binding();
        Spinner spinner14 = dialogApplySubjectRegistrationBinding20 != null ? dialogApplySubjectRegistrationBinding20.spinnerMdc2 : null;
        if (spinner14 != null) {
            spinner14.setAdapter((SpinnerAdapter) getSpinnerMdc2Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding21 = get_binding();
        Spinner spinner15 = dialogApplySubjectRegistrationBinding21 != null ? dialogApplySubjectRegistrationBinding21.spinnerMdc3 : null;
        if (spinner15 != null) {
            spinner15.setAdapter((SpinnerAdapter) getSpinnerMdc3Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding22 = get_binding();
        Spinner spinner16 = dialogApplySubjectRegistrationBinding22 != null ? dialogApplySubjectRegistrationBinding22.spinnerDsc1 : null;
        if (spinner16 != null) {
            spinner16.setAdapter((SpinnerAdapter) getSpinnerDsc1Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding23 = get_binding();
        Spinner spinner17 = dialogApplySubjectRegistrationBinding23 != null ? dialogApplySubjectRegistrationBinding23.spinnerDsc2 : null;
        if (spinner17 != null) {
            spinner17.setAdapter((SpinnerAdapter) getSpinnerDsc2Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding24 = get_binding();
        Spinner spinner18 = dialogApplySubjectRegistrationBinding24 != null ? dialogApplySubjectRegistrationBinding24.spinnerDsc3 : null;
        if (spinner18 != null) {
            spinner18.setAdapter((SpinnerAdapter) getSpinnerDsc3Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding25 = get_binding();
        Spinner spinner19 = dialogApplySubjectRegistrationBinding25 != null ? dialogApplySubjectRegistrationBinding25.spinnerAec1 : null;
        if (spinner19 != null) {
            spinner19.setAdapter((SpinnerAdapter) getSpinnerAec1Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding26 = get_binding();
        Spinner spinner20 = dialogApplySubjectRegistrationBinding26 != null ? dialogApplySubjectRegistrationBinding26.spinnerAec2 : null;
        if (spinner20 != null) {
            spinner20.setAdapter((SpinnerAdapter) getSpinnerAec2Adapter());
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding27 = get_binding();
        Spinner spinner21 = dialogApplySubjectRegistrationBinding27 != null ? dialogApplySubjectRegistrationBinding27.spinnerAec3 : null;
        if (spinner21 != null) {
            spinner21.setAdapter((SpinnerAdapter) getSpinnerAec3Adapter());
        }
        listenSpinnerResponse();
        listenRegisterResponse();
        listenSemResponse();
        listenResponse();
        listenUpdateResponse();
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding28 = get_binding();
        Spinner spinner22 = dialogApplySubjectRegistrationBinding28 != null ? dialogApplySubjectRegistrationBinding28.spinnerSemesterLastAttended : null;
        if (spinner22 != null) {
            spinner22.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.1
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner23;
                    if (!ApplySubjectRegistrationDialog.this.flag) {
                        ApplySubjectRegistrationDialog.this.flag = true;
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerAdapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (Intrinsics.areEqual(ApplySubjectRegistrationDialog.this.semId, ApplySubjectRegistrationDialog.this.getSpinnerAdapter().getSemester(i).getId())) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding29 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding29 != null && (spinner23 = dialogApplySubjectRegistrationBinding29.spinnerSemesterLastAttended) != null) {
                                    spinner23.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.semId = applySubjectRegistrationDialog.getSpinnerAdapter().getSemester(position).getId();
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.semId = applySubjectRegistrationDialog2.getSpinnerAdapter().getSemester(position).getId();
                    ApplySubjectRegistrationDialog.this.getApplySubjectRegistrationViewModel().getSpinnerData(ApplySubjectRegistrationDialog.this.semId);
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding29 = get_binding();
        Spinner spinner23 = dialogApplySubjectRegistrationBinding29 != null ? dialogApplySubjectRegistrationBinding29.spinnerMinor : null;
        if (spinner23 != null) {
            spinner23.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.2
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner24;
                    if (!ApplySubjectRegistrationDialog.this.flagMinor) {
                        ApplySubjectRegistrationDialog.this.flagMinor = true;
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.minor);
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.minor);
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerMinor1Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerMinor1Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.minor, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding30 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding30 != null && (spinner24 = dialogApplySubjectRegistrationBinding30.spinnerMinor) != null) {
                                    spinner24.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.minor = String.valueOf(applySubjectRegistrationDialog.getSpinnerMinor1Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.minor = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerMinor1Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding30 = get_binding();
        Spinner spinner24 = dialogApplySubjectRegistrationBinding30 != null ? dialogApplySubjectRegistrationBinding30.spinnerMinor2 : null;
        if (spinner24 != null) {
            spinner24.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.3
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner25;
                    if (!ApplySubjectRegistrationDialog.this.flagMinor2) {
                        ApplySubjectRegistrationDialog.this.flagMinor2 = true;
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.minor2);
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.minor2);
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerMinor2Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerMinor2Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.minor2, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding31 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding31 != null && (spinner25 = dialogApplySubjectRegistrationBinding31.spinnerMinor2) != null) {
                                    spinner25.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.minor2 = String.valueOf(applySubjectRegistrationDialog.getSpinnerMinor2Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.minor2 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerMinor2Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding31 = get_binding();
        Spinner spinner25 = dialogApplySubjectRegistrationBinding31 != null ? dialogApplySubjectRegistrationBinding31.spinnerMinor3 : null;
        if (spinner25 != null) {
            spinner25.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.4
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner26;
                    if (!ApplySubjectRegistrationDialog.this.flagMinor3) {
                        ApplySubjectRegistrationDialog.this.flagMinor3 = true;
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.minor3);
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.minor3);
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerMinor3Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerMinor3Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.minor3, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding32 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding32 != null && (spinner26 = dialogApplySubjectRegistrationBinding32.spinnerMinor3) != null) {
                                    spinner26.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.minor3 = String.valueOf(applySubjectRegistrationDialog.getSpinnerMinor3Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.minor3 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerMinor3Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding32 = get_binding();
        Spinner spinner26 = dialogApplySubjectRegistrationBinding32 != null ? dialogApplySubjectRegistrationBinding32.spinnerHonour : null;
        if (spinner26 != null) {
            spinner26.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.5
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner27;
                    if (!ApplySubjectRegistrationDialog.this.flagHonour) {
                        ApplySubjectRegistrationDialog.this.flagHonour = true;
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerHonourAdapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerHonourAdapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.honour, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding33 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding33 != null && (spinner27 = dialogApplySubjectRegistrationBinding33.spinnerHonour) != null) {
                                    spinner27.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.honour = String.valueOf(applySubjectRegistrationDialog.getSpinnerHonourAdapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.honour = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerHonourAdapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding33 = get_binding();
        Spinner spinner27 = dialogApplySubjectRegistrationBinding33 != null ? dialogApplySubjectRegistrationBinding33.spinnerElective1 : null;
        if (spinner27 != null) {
            spinner27.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.6
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner28;
                    if (!ApplySubjectRegistrationDialog.this.flagElective1) {
                        ApplySubjectRegistrationDialog.this.flagElective1 = true;
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerElective1Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerElective1Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.elective1, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding34 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding34 != null && (spinner28 = dialogApplySubjectRegistrationBinding34.spinnerElective1) != null) {
                                    spinner28.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.elective1 = String.valueOf(applySubjectRegistrationDialog.getSpinnerElective1Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.elective1 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerElective1Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding34 = get_binding();
        Spinner spinner28 = dialogApplySubjectRegistrationBinding34 != null ? dialogApplySubjectRegistrationBinding34.spinnerElective2 : null;
        if (spinner28 != null) {
            spinner28.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.7
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner29;
                    if (!ApplySubjectRegistrationDialog.this.flagElective2) {
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.elective2);
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.getSpinnerElective2Adapter().getSemester(1).getName());
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.elective2);
                        ApplySubjectRegistrationDialog.this.flagElective2 = true;
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerElective2Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerElective2Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.elective2, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding35 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding35 != null && (spinner29 = dialogApplySubjectRegistrationBinding35.spinnerElective2) != null) {
                                    spinner29.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.elective2 = String.valueOf(applySubjectRegistrationDialog.getSpinnerElective2Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.elective2 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerElective2Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding35 = get_binding();
        Spinner spinner29 = dialogApplySubjectRegistrationBinding35 != null ? dialogApplySubjectRegistrationBinding35.spinnerElective3 : null;
        if (spinner29 != null) {
            spinner29.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.8
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner30;
                    if (!ApplySubjectRegistrationDialog.this.flagElective3) {
                        ApplySubjectRegistrationDialog.this.flagElective3 = true;
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerElective3Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerElective3Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.elective3, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding36 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding36 != null && (spinner30 = dialogApplySubjectRegistrationBinding36.spinnerElective3) != null) {
                                    spinner30.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.elective3 = String.valueOf(applySubjectRegistrationDialog.getSpinnerElective3Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.elective3 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerElective3Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding36 = get_binding();
        Spinner spinner30 = dialogApplySubjectRegistrationBinding36 != null ? dialogApplySubjectRegistrationBinding36.spinnerGlobalElective : null;
        if (spinner30 != null) {
            spinner30.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.9
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner31;
                    if (!ApplySubjectRegistrationDialog.this.flagGlobalElective) {
                        ApplySubjectRegistrationDialog.this.flagGlobalElective = true;
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerGlobalElectiveAdapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerGlobalElectiveAdapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.globalElective, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding37 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding37 != null && (spinner31 = dialogApplySubjectRegistrationBinding37.spinnerGlobalElective) != null) {
                                    spinner31.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.globalElective = String.valueOf(applySubjectRegistrationDialog.getSpinnerGlobalElectiveAdapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.globalElective = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerGlobalElectiveAdapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding37 = get_binding();
        Spinner spinner31 = dialogApplySubjectRegistrationBinding37 != null ? dialogApplySubjectRegistrationBinding37.spinnerAdditionalElective1 : null;
        if (spinner31 != null) {
            spinner31.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.10
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner32;
                    if (!ApplySubjectRegistrationDialog.this.flagAdditionalElective1) {
                        ApplySubjectRegistrationDialog.this.flagAdditionalElective1 = true;
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerAdditionalElective1Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerAdditionalElective1Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.additionalElective1, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding38 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding38 != null && (spinner32 = dialogApplySubjectRegistrationBinding38.spinnerAdditionalElective1) != null) {
                                    spinner32.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.additionalElective1 = String.valueOf(applySubjectRegistrationDialog.getSpinnerAdditionalElective1Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.additionalElective1 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerAdditionalElective1Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding38 = get_binding();
        Spinner spinner32 = dialogApplySubjectRegistrationBinding38 != null ? dialogApplySubjectRegistrationBinding38.spinnerAdditionalElective2 : null;
        if (spinner32 != null) {
            spinner32.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.11
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner33;
                    if (!ApplySubjectRegistrationDialog.this.flagAdditionalElective2) {
                        ApplySubjectRegistrationDialog.this.flagAdditionalElective2 = true;
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerAdditionalElective2Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerAdditionalElective2Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.additionalElective2, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding39 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding39 != null && (spinner33 = dialogApplySubjectRegistrationBinding39.spinnerAdditionalElective2) != null) {
                                    spinner33.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.additionalElective2 = String.valueOf(applySubjectRegistrationDialog.getSpinnerAdditionalElective2Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.additionalElective2 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerAdditionalElective2Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding39 = get_binding();
        Spinner spinner33 = dialogApplySubjectRegistrationBinding39 != null ? dialogApplySubjectRegistrationBinding39.spinnerAdditionalElective3 : null;
        if (spinner33 != null) {
            spinner33.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.12
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner34;
                    if (!ApplySubjectRegistrationDialog.this.flagAdditionalElective3) {
                        ApplySubjectRegistrationDialog.this.flagAdditionalElective3 = true;
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerAdditionalElective3Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerAdditionalElective3Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.additionalElective3, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding40 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding40 != null && (spinner34 = dialogApplySubjectRegistrationBinding40.spinnerAdditionalElective3) != null) {
                                    spinner34.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.additionalElective3 = String.valueOf(applySubjectRegistrationDialog.getSpinnerAdditionalElective3Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.additionalElective3 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerAdditionalElective3Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding40 = get_binding();
        Spinner spinner34 = dialogApplySubjectRegistrationBinding40 != null ? dialogApplySubjectRegistrationBinding40.spinnerMdc1 : null;
        if (spinner34 != null) {
            spinner34.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.13
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner35;
                    if (!ApplySubjectRegistrationDialog.this.flagMdc1) {
                        ApplySubjectRegistrationDialog.this.flagMdc1 = true;
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.mdc1);
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.mdc1);
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerMdc1Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerMdc1Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.mdc1, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding41 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding41 != null && (spinner35 = dialogApplySubjectRegistrationBinding41.spinnerMdc1) != null) {
                                    spinner35.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.mdc1 = String.valueOf(applySubjectRegistrationDialog.getSpinnerMdc1Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.mdc1 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerMdc1Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding41 = get_binding();
        Spinner spinner35 = dialogApplySubjectRegistrationBinding41 != null ? dialogApplySubjectRegistrationBinding41.spinnerMdc2 : null;
        if (spinner35 != null) {
            spinner35.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.14
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner36;
                    if (!ApplySubjectRegistrationDialog.this.flagMdc2) {
                        ApplySubjectRegistrationDialog.this.flagMdc2 = true;
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.mdc2);
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.mdc2);
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerMdc2Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerMdc2Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.mdc2, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding42 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding42 != null && (spinner36 = dialogApplySubjectRegistrationBinding42.spinnerMdc2) != null) {
                                    spinner36.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.mdc2 = String.valueOf(applySubjectRegistrationDialog.getSpinnerMdc2Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.mdc2 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerMdc2Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding42 = get_binding();
        Spinner spinner36 = dialogApplySubjectRegistrationBinding42 != null ? dialogApplySubjectRegistrationBinding42.spinnerMdc3 : null;
        if (spinner36 != null) {
            spinner36.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.15
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner37;
                    if (!ApplySubjectRegistrationDialog.this.flagMdc3) {
                        ApplySubjectRegistrationDialog.this.flagMdc3 = true;
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.mdc3);
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.mdc3);
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerMdc3Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerMdc3Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.mdc3, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding43 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding43 != null && (spinner37 = dialogApplySubjectRegistrationBinding43.spinnerMdc3) != null) {
                                    spinner37.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.mdc3 = String.valueOf(applySubjectRegistrationDialog.getSpinnerMdc3Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.mdc3 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerMdc3Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding43 = get_binding();
        Spinner spinner37 = dialogApplySubjectRegistrationBinding43 != null ? dialogApplySubjectRegistrationBinding43.spinnerDsc1 : null;
        if (spinner37 != null) {
            spinner37.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.16
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner38;
                    if (!ApplySubjectRegistrationDialog.this.flagDsc1) {
                        ApplySubjectRegistrationDialog.this.flagDsc1 = true;
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.dsc1);
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.dsc1);
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerDsc1Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerDsc1Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.dsc1, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding44 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding44 != null && (spinner38 = dialogApplySubjectRegistrationBinding44.spinnerDsc1) != null) {
                                    spinner38.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.dsc1 = String.valueOf(applySubjectRegistrationDialog.getSpinnerDsc1Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.dsc1 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerDsc1Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding44 = get_binding();
        Spinner spinner38 = dialogApplySubjectRegistrationBinding44 != null ? dialogApplySubjectRegistrationBinding44.spinnerDsc2 : null;
        if (spinner38 != null) {
            spinner38.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.17
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner39;
                    if (!ApplySubjectRegistrationDialog.this.flagDsc2) {
                        ApplySubjectRegistrationDialog.this.flagDsc2 = true;
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.dsc2);
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.dsc2);
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerDsc2Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerDsc2Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.dsc2, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding45 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding45 != null && (spinner39 = dialogApplySubjectRegistrationBinding45.spinnerDsc2) != null) {
                                    spinner39.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.dsc2 = String.valueOf(applySubjectRegistrationDialog.getSpinnerDsc2Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.dsc2 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerDsc2Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding45 = get_binding();
        Spinner spinner39 = dialogApplySubjectRegistrationBinding45 != null ? dialogApplySubjectRegistrationBinding45.spinnerDsc3 : null;
        if (spinner39 != null) {
            spinner39.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.18
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner40;
                    if (!ApplySubjectRegistrationDialog.this.flagDsc3) {
                        ApplySubjectRegistrationDialog.this.flagDsc3 = true;
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.dsc3);
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.dsc3);
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerDsc3Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerDsc3Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.dsc3, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding46 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding46 != null && (spinner40 = dialogApplySubjectRegistrationBinding46.spinnerDsc3) != null) {
                                    spinner40.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.dsc3 = String.valueOf(applySubjectRegistrationDialog.getSpinnerDsc3Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.dsc3 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerDsc3Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding46 = get_binding();
        Spinner spinner40 = dialogApplySubjectRegistrationBinding46 != null ? dialogApplySubjectRegistrationBinding46.spinnerAec1 : null;
        if (spinner40 != null) {
            spinner40.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.19
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner41;
                    if (!ApplySubjectRegistrationDialog.this.flagAec1) {
                        ApplySubjectRegistrationDialog.this.flagAec1 = true;
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.aec1);
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.aec1);
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerAec1Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerAec1Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.aec1, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding47 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding47 != null && (spinner41 = dialogApplySubjectRegistrationBinding47.spinnerAec1) != null) {
                                    spinner41.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.aec1 = String.valueOf(applySubjectRegistrationDialog.getSpinnerAec1Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.aec1 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerAec1Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding47 = get_binding();
        Spinner spinner41 = dialogApplySubjectRegistrationBinding47 != null ? dialogApplySubjectRegistrationBinding47.spinnerAec2 : null;
        if (spinner41 != null) {
            spinner41.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.20
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner42;
                    if (!ApplySubjectRegistrationDialog.this.flagAec2) {
                        ApplySubjectRegistrationDialog.this.flagAec2 = true;
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.aec2);
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.aec2);
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerAec2Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerAec2Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.aec2, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding48 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding48 != null && (spinner42 = dialogApplySubjectRegistrationBinding48.spinnerAec2) != null) {
                                    spinner42.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.aec2 = String.valueOf(applySubjectRegistrationDialog.getSpinnerAec2Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.aec2 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerAec2Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding48 = get_binding();
        Spinner spinner42 = dialogApplySubjectRegistrationBinding48 != null ? dialogApplySubjectRegistrationBinding48.spinnerAec3 : null;
        if (spinner42 != null) {
            spinner42.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.setUp.21
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner43;
                    if (!ApplySubjectRegistrationDialog.this.flagAec3) {
                        ApplySubjectRegistrationDialog.this.flagAec3 = true;
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.aec3);
                        System.out.println((Object) ApplySubjectRegistrationDialog.this.aec3);
                        int count = ApplySubjectRegistrationDialog.this.getSpinnerAec3Adapter().getCount();
                        for (int i = 0; i < count; i++) {
                            if (StringsKt.contains$default((CharSequence) ApplySubjectRegistrationDialog.this.getSpinnerAec3Adapter().getSemester(i).getName(), (CharSequence) ApplySubjectRegistrationDialog.this.aec3, false, 2, (Object) null)) {
                                DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding49 = ApplySubjectRegistrationDialog.this.get_binding();
                                if (dialogApplySubjectRegistrationBinding49 != null && (spinner43 = dialogApplySubjectRegistrationBinding49.spinnerAec3) != null) {
                                    spinner43.setSelection(i);
                                }
                                ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                                applySubjectRegistrationDialog.aec3 = String.valueOf(applySubjectRegistrationDialog.getSpinnerAec3Adapter().getSemester(position).getId());
                                return;
                            }
                        }
                        return;
                    }
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog2 = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog2.aec3 = position == 0 ? "00000" : String.valueOf(applySubjectRegistrationDialog2.getSpinnerAec3Adapter().getSemester(position).getId());
                }
            });
        }
        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding49 = get_binding();
        if (dialogApplySubjectRegistrationBinding49 == null || (textView = dialogApplySubjectRegistrationBinding49.registerBtn) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ApplySubjectRegistrationDialog.setUp$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(ApplySubjectRegistrationDialog this$0, View view) {
        TextView textView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        System.out.println((Object) this$0.minor);
        System.out.println((Object) this$0.minor);
        HashMap map = new HashMap();
        map.clear();
        if (!Intrinsics.areEqual(this$0.id, "")) {
            String str = this$0.id;
            Intrinsics.checkNotNull(str);
            map.put("id", str);
        } else {
            map.put("sem_id", this$0.semId);
        }
        HashMap map2 = map;
        map2.put("register", StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
        if (!Intrinsics.areEqual(this$0.minor, "00000")) {
            map2.put("subject[minor][1]", this$0.minor);
        }
        if (!Intrinsics.areEqual(this$0.minor2, "00000")) {
            map2.put("subject[minor][2]", this$0.minor2);
        }
        if (!Intrinsics.areEqual(this$0.minor3, "00000")) {
            map2.put("subject[minor][3]", this$0.minor3);
        }
        if (!Intrinsics.areEqual(this$0.mdc1, "00000")) {
            map2.put("subject[mdc][1]", this$0.mdc1);
        }
        if (!Intrinsics.areEqual(this$0.mdc2, "00000")) {
            map2.put("subject[mdc][2]", this$0.mdc2);
        }
        if (!Intrinsics.areEqual(this$0.mdc3, "00000")) {
            map2.put("subject[mdc][3]", this$0.mdc3);
        }
        if (!Intrinsics.areEqual(this$0.aec1, "00000")) {
            map2.put("subject[aec][1]", this$0.aec1);
        }
        if (!Intrinsics.areEqual(this$0.aec2, "00000")) {
            map2.put("subject[aec][2]", this$0.aec2);
        }
        if (!Intrinsics.areEqual(this$0.aec3, "00000")) {
            map2.put("subject[aec][3]", this$0.aec3);
        }
        if (!Intrinsics.areEqual(this$0.dsc1, "00000")) {
            map2.put("subject[dsc][1]", this$0.dsc1);
        }
        if (!Intrinsics.areEqual(this$0.dsc2, "00000")) {
            map2.put("subject[dsc][2]", this$0.dsc2);
        }
        if (!Intrinsics.areEqual(this$0.dsc3, "00000")) {
            map2.put("subject[dsc][3]", this$0.dsc3);
        }
        if (!Intrinsics.areEqual(this$0.honour, "00000")) {
            map2.put("subject[honour][1]", this$0.honour);
        }
        if (!Intrinsics.areEqual(this$0.elective1, "00000")) {
            map2.put("subject[elective][1]", this$0.elective1);
        }
        if (!Intrinsics.areEqual(this$0.elective2, "00000")) {
            map2.put("subject[elective][2]", this$0.elective2);
        }
        if (!Intrinsics.areEqual(this$0.elective3, "00000")) {
            map2.put("subject[elective][3]", this$0.elective3);
        }
        if (!Intrinsics.areEqual(this$0.globalElective, "00000")) {
            map2.put("subject[globalelective][1]", this$0.globalElective);
        }
        if (!Intrinsics.areEqual(this$0.additionalElective1, "00000")) {
            map2.put("subject[additionalelective][1]", this$0.additionalElective1);
        }
        if (!Intrinsics.areEqual(this$0.additionalElective2, "00000")) {
            map2.put("subject[additionalelective][2]", this$0.additionalElective2);
        }
        if (!Intrinsics.areEqual(this$0.additionalElective3, "00000")) {
            map2.put("subject[additionalelective][3]", this$0.additionalElective3);
        }
        System.out.println(map);
        System.out.println(map);
        if (!Intrinsics.areEqual(this$0.id, "")) {
            this$0.getApplySubjectRegistrationViewModel().getUpdateData(map2);
            return;
        }
        System.out.println((Object) ("minor 1: " + this$0.minor));
        System.out.println((Object) ("honour 1: " + this$0.honour));
        System.out.println((Object) ("elective2 1: " + this$0.elective2));
        System.out.println((Object) ("globalElective 1: " + this$0.globalElective));
        System.out.println((Object) ("additionalElective2 1: " + this$0.additionalElective2));
        System.out.println((Object) this$0.honour);
        System.out.println((Object) this$0.elective2);
        System.out.println((Object) this$0.globalElective);
        System.out.println((Object) this$0.additionalElective2);
        if (Intrinsics.areEqual(this$0.honour, "00000") && Intrinsics.areEqual(this$0.minor, "00000") && Intrinsics.areEqual(this$0.minor2, "00000") && Intrinsics.areEqual(this$0.minor3, "00000") && Intrinsics.areEqual(this$0.elective1, "00000") && Intrinsics.areEqual(this$0.elective2, "00000") && Intrinsics.areEqual(this$0.elective3, "00000") && Intrinsics.areEqual(this$0.globalElective, "00000") && Intrinsics.areEqual(this$0.additionalElective1, "00000") && Intrinsics.areEqual(this$0.additionalElective2, "00000") && Intrinsics.areEqual(this$0.additionalElective3, "00000") && Intrinsics.areEqual(this$0.mdc1, "00000") && Intrinsics.areEqual(this$0.mdc2, "00000") && Intrinsics.areEqual(this$0.mdc3, "00000") && Intrinsics.areEqual(this$0.aec1, "00000") && Intrinsics.areEqual(this$0.aec2, "00000") && Intrinsics.areEqual(this$0.aec3, "00000") && Intrinsics.areEqual(this$0.dsc1, "00000") && Intrinsics.areEqual(this$0.dsc2, "00000") && Intrinsics.areEqual(this$0.dsc3, "00000")) {
            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding = this$0.get_binding();
            if (dialogApplySubjectRegistrationBinding == null || (textView = dialogApplySubjectRegistrationBinding.registerBtn) == null) {
                return;
            }
            ToastExtKt.showErrorToast(textView, "Please choose at-least one subject before registering.");
            return;
        }
        System.out.println((Object) ("minor 1: " + this$0.minor));
        System.out.println((Object) ("honour 1: " + this$0.honour));
        System.out.println((Object) ("elective2 1: " + this$0.elective2));
        System.out.println((Object) ("globalElective 1: " + this$0.globalElective));
        System.out.println((Object) ("additionalElective2 1: " + this$0.additionalElective2));
        this$0.getApplySubjectRegistrationViewModel().getRegisterData(map2);
    }

    private final void listenResponse() {
        getApplySubjectRegistrationViewModel().getResponse().observe(getViewLifecycleOwner(), new ApplySubjectRegistrationDialog$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends ViewSubjectRegistrationResponse>, Unit>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.listenResponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$listenResponse$1$WhenMappings */
            /* JADX INFO: compiled from: ApplySubjectRegistrationDialog.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Resource<? extends ViewSubjectRegistrationResponse> resource) {
                invoke2((Resource<ViewSubjectRegistrationResponse>) resource);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Resource<ViewSubjectRegistrationResponse> resource) {
                LinearLayout linearLayout;
                TextView textView;
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        ApplySubjectRegistrationDialog.this.showProgress();
                        return;
                    }
                    if (i == 3) {
                        ApplySubjectRegistrationDialog.this.hideProgress();
                        return;
                    }
                    if (i != 4) {
                        return;
                    }
                    ApplySubjectRegistrationDialog.this.hideProgress();
                    DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding = ApplySubjectRegistrationDialog.this.get_binding();
                    if (dialogApplySubjectRegistrationBinding == null || (textView = dialogApplySubjectRegistrationBinding.registerBtn) == null) {
                        return;
                    }
                    String message = resource.getMessage();
                    Intrinsics.checkNotNull(message);
                    ToastExtKt.showErrorToast(textView, message);
                    return;
                }
                ApplySubjectRegistrationDialog.this.hideProgress();
                ViewSubjectRegistrationResponse data = resource.getData();
                if (data != null) {
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                    applySubjectRegistrationDialog.semId = data.getSem_id();
                    DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding2 = applySubjectRegistrationDialog.get_binding();
                    TextView textView2 = dialogApplySubjectRegistrationBinding2 != null ? dialogApplySubjectRegistrationBinding2.semesterTv : null;
                    if (textView2 != null) {
                        textView2.setText(data.getSemester());
                    }
                    if (!Intrinsics.areEqual("", "")) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding3 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout2 = dialogApplySubjectRegistrationBinding3 != null ? dialogApplySubjectRegistrationBinding3.minorLyt : null;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(0);
                        }
                        applySubjectRegistrationDialog.minor = "";
                    } else {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding4 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout3 = dialogApplySubjectRegistrationBinding4 != null ? dialogApplySubjectRegistrationBinding4.minorLyt : null;
                        if (linearLayout3 != null) {
                            linearLayout3.setVisibility(8);
                        }
                    }
                    if (!Intrinsics.areEqual("", "")) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding5 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout4 = dialogApplySubjectRegistrationBinding5 != null ? dialogApplySubjectRegistrationBinding5.minor2Lyt : null;
                        if (linearLayout4 != null) {
                            linearLayout4.setVisibility(0);
                        }
                        applySubjectRegistrationDialog.minor2 = "";
                    } else {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding6 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout5 = dialogApplySubjectRegistrationBinding6 != null ? dialogApplySubjectRegistrationBinding6.minor2Lyt : null;
                        if (linearLayout5 != null) {
                            linearLayout5.setVisibility(8);
                        }
                    }
                    if (!Intrinsics.areEqual("", "")) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding7 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout6 = dialogApplySubjectRegistrationBinding7 != null ? dialogApplySubjectRegistrationBinding7.minor3Lyt : null;
                        if (linearLayout6 != null) {
                            linearLayout6.setVisibility(0);
                        }
                        applySubjectRegistrationDialog.minor3 = "";
                    } else {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding8 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout7 = dialogApplySubjectRegistrationBinding8 != null ? dialogApplySubjectRegistrationBinding8.minor3Lyt : null;
                        if (linearLayout7 != null) {
                            linearLayout7.setVisibility(8);
                        }
                    }
                    if (!Intrinsics.areEqual("", "")) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding9 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout8 = dialogApplySubjectRegistrationBinding9 != null ? dialogApplySubjectRegistrationBinding9.elective1Lyt : null;
                        if (linearLayout8 != null) {
                            linearLayout8.setVisibility(0);
                        }
                        applySubjectRegistrationDialog.elective1 = "";
                    } else {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding10 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout9 = dialogApplySubjectRegistrationBinding10 != null ? dialogApplySubjectRegistrationBinding10.elective1Lyt : null;
                        if (linearLayout9 != null) {
                            linearLayout9.setVisibility(8);
                        }
                    }
                    if (!Intrinsics.areEqual("", "")) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding11 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout10 = dialogApplySubjectRegistrationBinding11 != null ? dialogApplySubjectRegistrationBinding11.elective2Lyt : null;
                        if (linearLayout10 != null) {
                            linearLayout10.setVisibility(0);
                        }
                        applySubjectRegistrationDialog.elective2 = "";
                    } else {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding12 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout11 = dialogApplySubjectRegistrationBinding12 != null ? dialogApplySubjectRegistrationBinding12.elective2Lyt : null;
                        if (linearLayout11 != null) {
                            linearLayout11.setVisibility(8);
                        }
                    }
                    if (!Intrinsics.areEqual("", "")) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding13 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout12 = dialogApplySubjectRegistrationBinding13 != null ? dialogApplySubjectRegistrationBinding13.elective1Lyt : null;
                        if (linearLayout12 != null) {
                            linearLayout12.setVisibility(0);
                        }
                        applySubjectRegistrationDialog.elective1 = "";
                    } else {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding14 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout13 = dialogApplySubjectRegistrationBinding14 != null ? dialogApplySubjectRegistrationBinding14.elective1Lyt : null;
                        if (linearLayout13 != null) {
                            linearLayout13.setVisibility(8);
                        }
                    }
                    if (!Intrinsics.areEqual("", "")) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding15 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout14 = dialogApplySubjectRegistrationBinding15 != null ? dialogApplySubjectRegistrationBinding15.elective2Lyt : null;
                        if (linearLayout14 != null) {
                            linearLayout14.setVisibility(0);
                        }
                        applySubjectRegistrationDialog.elective2 = "";
                    } else {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding16 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout15 = dialogApplySubjectRegistrationBinding16 != null ? dialogApplySubjectRegistrationBinding16.elective2Lyt : null;
                        if (linearLayout15 != null) {
                            linearLayout15.setVisibility(8);
                        }
                    }
                    if (!Intrinsics.areEqual("", "")) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding17 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout16 = dialogApplySubjectRegistrationBinding17 != null ? dialogApplySubjectRegistrationBinding17.additionalElective1Lyt : null;
                        if (linearLayout16 != null) {
                            linearLayout16.setVisibility(0);
                        }
                        applySubjectRegistrationDialog.additionalElective1 = "";
                    } else {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding18 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout17 = dialogApplySubjectRegistrationBinding18 != null ? dialogApplySubjectRegistrationBinding18.additionalElective1Lyt : null;
                        if (linearLayout17 != null) {
                            linearLayout17.setVisibility(8);
                        }
                    }
                    if (!Intrinsics.areEqual("", "")) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding19 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout18 = dialogApplySubjectRegistrationBinding19 != null ? dialogApplySubjectRegistrationBinding19.additionalElective2Lyt : null;
                        if (linearLayout18 != null) {
                            linearLayout18.setVisibility(0);
                        }
                        applySubjectRegistrationDialog.additionalElective2 = "";
                    } else {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding20 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout19 = dialogApplySubjectRegistrationBinding20 != null ? dialogApplySubjectRegistrationBinding20.additionalElective2Lyt : null;
                        if (linearLayout19 != null) {
                            linearLayout19.setVisibility(8);
                        }
                    }
                    if (!Intrinsics.areEqual("", "")) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding21 = applySubjectRegistrationDialog.get_binding();
                        linearLayout = dialogApplySubjectRegistrationBinding21 != null ? dialogApplySubjectRegistrationBinding21.additionalElective3Lyt : null;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(0);
                        }
                        applySubjectRegistrationDialog.additionalElective3 = "";
                    } else {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding22 = applySubjectRegistrationDialog.get_binding();
                        linearLayout = dialogApplySubjectRegistrationBinding22 != null ? dialogApplySubjectRegistrationBinding22.additionalElective3Lyt : null;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(8);
                        }
                    }
                    System.out.println((Object) applySubjectRegistrationDialog.elective1);
                    System.out.println((Object) applySubjectRegistrationDialog.elective1);
                    applySubjectRegistrationDialog.getApplySubjectRegistrationViewModel().getSpinnerData(applySubjectRegistrationDialog.semId);
                }
            }
        }));
    }

    private final void listenSemResponse() {
        getApplySubjectRegistrationViewModel().getSemResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ApplySubjectRegistrationDialog.listenSemResponse$lambda$3(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenSemResponse$lambda$3(ApplySubjectRegistrationDialog this$0, Resource resource) {
        Spinner spinner;
        Spinner spinner2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i != 1) {
            if (i == 3) {
                this$0.hideProgress();
                return;
            }
            if (i != 4) {
                return;
            }
            this$0.hideProgress();
            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding = this$0.get_binding();
            if (dialogApplySubjectRegistrationBinding == null || (spinner2 = dialogApplySubjectRegistrationBinding.spinnerSemesterLastAttended) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(spinner2, message);
            return;
        }
        ArrayList<Semester> arrayList = (ArrayList) resource.getData();
        if (arrayList != null) {
            this$0.getSpinnerAdapter().addItems(arrayList);
            int count = this$0.getSpinnerAdapter().getCount();
            for (int i2 = 0; i2 < count; i2++) {
                if (Intrinsics.areEqual(this$0.getPreference().getUserSemId(), this$0.getSpinnerAdapter().getSemester(i2).getId())) {
                    DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding2 = this$0.get_binding();
                    if (dialogApplySubjectRegistrationBinding2 == null || (spinner = dialogApplySubjectRegistrationBinding2.spinnerSemesterLastAttended) == null) {
                        return;
                    }
                    spinner.setSelection(i2);
                    return;
                }
            }
        }
    }

    private final void listenSpinnerResponse() {
        getApplySubjectRegistrationViewModel().getSpinnerResponse().observe(getViewLifecycleOwner(), new ApplySubjectRegistrationDialog$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends SubjectSpinnerResponse>, Unit>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.listenSpinnerResponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$listenSpinnerResponse$1$WhenMappings */
            /* JADX INFO: compiled from: ApplySubjectRegistrationDialog.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Resource<? extends SubjectSpinnerResponse> resource) {
                invoke2((Resource<SubjectSpinnerResponse>) resource);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Resource<SubjectSpinnerResponse> resource) {
                TextView textView;
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        ApplySubjectRegistrationDialog.this.showProgress();
                        return;
                    }
                    if (i == 3) {
                        ApplySubjectRegistrationDialog.this.hideProgress();
                        return;
                    }
                    if (i != 4) {
                        return;
                    }
                    ApplySubjectRegistrationDialog.this.hideProgress();
                    DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding = ApplySubjectRegistrationDialog.this.get_binding();
                    if (dialogApplySubjectRegistrationBinding == null || (textView = dialogApplySubjectRegistrationBinding.registerBtn) == null) {
                        return;
                    }
                    String message = resource.getMessage();
                    Intrinsics.checkNotNull(message);
                    ToastExtKt.showErrorToast(textView, message);
                    return;
                }
                ApplySubjectRegistrationDialog.this.hideProgress();
                SubjectSpinnerResponse data = resource.getData();
                if (data != null) {
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                    if (data.getHonour().size() == 0) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding2 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout = dialogApplySubjectRegistrationBinding2 != null ? dialogApplySubjectRegistrationBinding2.honourLyt : null;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(8);
                        }
                    } else {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding3 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout2 = dialogApplySubjectRegistrationBinding3 != null ? dialogApplySubjectRegistrationBinding3.honourLyt : null;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(0);
                        }
                    }
                    try {
                        if (data.getMinor_1().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding4 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout3 = dialogApplySubjectRegistrationBinding4 != null ? dialogApplySubjectRegistrationBinding4.minorLyt : null;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding5 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout4 = dialogApplySubjectRegistrationBinding5 != null ? dialogApplySubjectRegistrationBinding5.minorLyt : null;
                            if (linearLayout4 != null) {
                                linearLayout4.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding6 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout5 = dialogApplySubjectRegistrationBinding6 != null ? dialogApplySubjectRegistrationBinding6.minorLyt : null;
                        if (linearLayout5 != null) {
                            linearLayout5.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getMinor_2().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding7 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout6 = dialogApplySubjectRegistrationBinding7 != null ? dialogApplySubjectRegistrationBinding7.minor2Lyt : null;
                            if (linearLayout6 != null) {
                                linearLayout6.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding8 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout7 = dialogApplySubjectRegistrationBinding8 != null ? dialogApplySubjectRegistrationBinding8.minor2Lyt : null;
                            if (linearLayout7 != null) {
                                linearLayout7.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused2) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding9 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout8 = dialogApplySubjectRegistrationBinding9 != null ? dialogApplySubjectRegistrationBinding9.minor2Lyt : null;
                        if (linearLayout8 != null) {
                            linearLayout8.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getMinor_3().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding10 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout9 = dialogApplySubjectRegistrationBinding10 != null ? dialogApplySubjectRegistrationBinding10.minor3Lyt : null;
                            if (linearLayout9 != null) {
                                linearLayout9.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding11 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout10 = dialogApplySubjectRegistrationBinding11 != null ? dialogApplySubjectRegistrationBinding11.minor3Lyt : null;
                            if (linearLayout10 != null) {
                                linearLayout10.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused3) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding12 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout11 = dialogApplySubjectRegistrationBinding12 != null ? dialogApplySubjectRegistrationBinding12.minor3Lyt : null;
                        if (linearLayout11 != null) {
                            linearLayout11.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getElective_1().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding13 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout12 = dialogApplySubjectRegistrationBinding13 != null ? dialogApplySubjectRegistrationBinding13.elective1Lyt : null;
                            if (linearLayout12 != null) {
                                linearLayout12.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding14 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout13 = dialogApplySubjectRegistrationBinding14 != null ? dialogApplySubjectRegistrationBinding14.elective1Lyt : null;
                            if (linearLayout13 != null) {
                                linearLayout13.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused4) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding15 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout14 = dialogApplySubjectRegistrationBinding15 != null ? dialogApplySubjectRegistrationBinding15.elective1Lyt : null;
                        if (linearLayout14 != null) {
                            linearLayout14.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getElective_2().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding16 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout15 = dialogApplySubjectRegistrationBinding16 != null ? dialogApplySubjectRegistrationBinding16.elective2Lyt : null;
                            if (linearLayout15 != null) {
                                linearLayout15.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding17 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout16 = dialogApplySubjectRegistrationBinding17 != null ? dialogApplySubjectRegistrationBinding17.elective2Lyt : null;
                            if (linearLayout16 != null) {
                                linearLayout16.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused5) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding18 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout17 = dialogApplySubjectRegistrationBinding18 != null ? dialogApplySubjectRegistrationBinding18.elective2Lyt : null;
                        if (linearLayout17 != null) {
                            linearLayout17.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getElective_3().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding19 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout18 = dialogApplySubjectRegistrationBinding19 != null ? dialogApplySubjectRegistrationBinding19.elective3Lyt : null;
                            if (linearLayout18 != null) {
                                linearLayout18.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding20 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout19 = dialogApplySubjectRegistrationBinding20 != null ? dialogApplySubjectRegistrationBinding20.elective3Lyt : null;
                            if (linearLayout19 != null) {
                                linearLayout19.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused6) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding21 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout20 = dialogApplySubjectRegistrationBinding21 != null ? dialogApplySubjectRegistrationBinding21.elective3Lyt : null;
                        if (linearLayout20 != null) {
                            linearLayout20.setVisibility(8);
                        }
                    }
                    if (data.getGlobalelective().size() == 0) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding22 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout21 = dialogApplySubjectRegistrationBinding22 != null ? dialogApplySubjectRegistrationBinding22.globalElectiveLyt : null;
                        if (linearLayout21 != null) {
                            linearLayout21.setVisibility(8);
                        }
                    } else {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding23 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout22 = dialogApplySubjectRegistrationBinding23 != null ? dialogApplySubjectRegistrationBinding23.globalElectiveLyt : null;
                        if (linearLayout22 != null) {
                            linearLayout22.setVisibility(0);
                        }
                    }
                    try {
                        if (data.getAdditionalelective_1().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding24 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout23 = dialogApplySubjectRegistrationBinding24 != null ? dialogApplySubjectRegistrationBinding24.additionalElective1Lyt : null;
                            if (linearLayout23 != null) {
                                linearLayout23.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding25 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout24 = dialogApplySubjectRegistrationBinding25 != null ? dialogApplySubjectRegistrationBinding25.additionalElective1Lyt : null;
                            if (linearLayout24 != null) {
                                linearLayout24.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused7) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding26 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout25 = dialogApplySubjectRegistrationBinding26 != null ? dialogApplySubjectRegistrationBinding26.additionalElective1Lyt : null;
                        if (linearLayout25 != null) {
                            linearLayout25.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getAdditionalelective_2().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding27 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout26 = dialogApplySubjectRegistrationBinding27 != null ? dialogApplySubjectRegistrationBinding27.additionalElective2Lyt : null;
                            if (linearLayout26 != null) {
                                linearLayout26.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding28 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout27 = dialogApplySubjectRegistrationBinding28 != null ? dialogApplySubjectRegistrationBinding28.additionalElective2Lyt : null;
                            if (linearLayout27 != null) {
                                linearLayout27.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused8) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding29 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout28 = dialogApplySubjectRegistrationBinding29 != null ? dialogApplySubjectRegistrationBinding29.additionalElective2Lyt : null;
                        if (linearLayout28 != null) {
                            linearLayout28.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getAdditionalelective_3().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding30 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout29 = dialogApplySubjectRegistrationBinding30 != null ? dialogApplySubjectRegistrationBinding30.additionalElective3Lyt : null;
                            if (linearLayout29 != null) {
                                linearLayout29.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding31 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout30 = dialogApplySubjectRegistrationBinding31 != null ? dialogApplySubjectRegistrationBinding31.additionalElective3Lyt : null;
                            if (linearLayout30 != null) {
                                linearLayout30.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused9) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding32 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout31 = dialogApplySubjectRegistrationBinding32 != null ? dialogApplySubjectRegistrationBinding32.additionalElective3Lyt : null;
                        if (linearLayout31 != null) {
                            linearLayout31.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getMdc_1().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding33 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout32 = dialogApplySubjectRegistrationBinding33 != null ? dialogApplySubjectRegistrationBinding33.mdc1Lyt : null;
                            if (linearLayout32 != null) {
                                linearLayout32.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding34 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout33 = dialogApplySubjectRegistrationBinding34 != null ? dialogApplySubjectRegistrationBinding34.mdc1Lyt : null;
                            if (linearLayout33 != null) {
                                linearLayout33.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused10) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding35 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout34 = dialogApplySubjectRegistrationBinding35 != null ? dialogApplySubjectRegistrationBinding35.mdc1Lyt : null;
                        if (linearLayout34 != null) {
                            linearLayout34.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getMdc_2().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding36 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout35 = dialogApplySubjectRegistrationBinding36 != null ? dialogApplySubjectRegistrationBinding36.mdc2Lyt : null;
                            if (linearLayout35 != null) {
                                linearLayout35.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding37 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout36 = dialogApplySubjectRegistrationBinding37 != null ? dialogApplySubjectRegistrationBinding37.mdc2Lyt : null;
                            if (linearLayout36 != null) {
                                linearLayout36.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused11) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding38 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout37 = dialogApplySubjectRegistrationBinding38 != null ? dialogApplySubjectRegistrationBinding38.mdc2Lyt : null;
                        if (linearLayout37 != null) {
                            linearLayout37.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getMdc_3().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding39 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout38 = dialogApplySubjectRegistrationBinding39 != null ? dialogApplySubjectRegistrationBinding39.mdc3Lyt : null;
                            if (linearLayout38 != null) {
                                linearLayout38.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding40 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout39 = dialogApplySubjectRegistrationBinding40 != null ? dialogApplySubjectRegistrationBinding40.mdc3Lyt : null;
                            if (linearLayout39 != null) {
                                linearLayout39.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused12) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding41 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout40 = dialogApplySubjectRegistrationBinding41 != null ? dialogApplySubjectRegistrationBinding41.mdc3Lyt : null;
                        if (linearLayout40 != null) {
                            linearLayout40.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getAec_1().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding42 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout41 = dialogApplySubjectRegistrationBinding42 != null ? dialogApplySubjectRegistrationBinding42.aec1Lyt : null;
                            if (linearLayout41 != null) {
                                linearLayout41.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding43 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout42 = dialogApplySubjectRegistrationBinding43 != null ? dialogApplySubjectRegistrationBinding43.aec1Lyt : null;
                            if (linearLayout42 != null) {
                                linearLayout42.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused13) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding44 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout43 = dialogApplySubjectRegistrationBinding44 != null ? dialogApplySubjectRegistrationBinding44.aec1Lyt : null;
                        if (linearLayout43 != null) {
                            linearLayout43.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getAec_2().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding45 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout44 = dialogApplySubjectRegistrationBinding45 != null ? dialogApplySubjectRegistrationBinding45.aec2Lyt : null;
                            if (linearLayout44 != null) {
                                linearLayout44.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding46 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout45 = dialogApplySubjectRegistrationBinding46 != null ? dialogApplySubjectRegistrationBinding46.aec2Lyt : null;
                            if (linearLayout45 != null) {
                                linearLayout45.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused14) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding47 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout46 = dialogApplySubjectRegistrationBinding47 != null ? dialogApplySubjectRegistrationBinding47.aec2Lyt : null;
                        if (linearLayout46 != null) {
                            linearLayout46.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getAec_3().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding48 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout47 = dialogApplySubjectRegistrationBinding48 != null ? dialogApplySubjectRegistrationBinding48.aec3Lyt : null;
                            if (linearLayout47 != null) {
                                linearLayout47.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding49 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout48 = dialogApplySubjectRegistrationBinding49 != null ? dialogApplySubjectRegistrationBinding49.aec3Lyt : null;
                            if (linearLayout48 != null) {
                                linearLayout48.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused15) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding50 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout49 = dialogApplySubjectRegistrationBinding50 != null ? dialogApplySubjectRegistrationBinding50.aec3Lyt : null;
                        if (linearLayout49 != null) {
                            linearLayout49.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getDsc_1().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding51 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout50 = dialogApplySubjectRegistrationBinding51 != null ? dialogApplySubjectRegistrationBinding51.dsc1Lyt : null;
                            if (linearLayout50 != null) {
                                linearLayout50.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding52 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout51 = dialogApplySubjectRegistrationBinding52 != null ? dialogApplySubjectRegistrationBinding52.dsc1Lyt : null;
                            if (linearLayout51 != null) {
                                linearLayout51.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused16) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding53 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout52 = dialogApplySubjectRegistrationBinding53 != null ? dialogApplySubjectRegistrationBinding53.dsc1Lyt : null;
                        if (linearLayout52 != null) {
                            linearLayout52.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getDsc_2().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding54 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout53 = dialogApplySubjectRegistrationBinding54 != null ? dialogApplySubjectRegistrationBinding54.dsc2Lyt : null;
                            if (linearLayout53 != null) {
                                linearLayout53.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding55 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout54 = dialogApplySubjectRegistrationBinding55 != null ? dialogApplySubjectRegistrationBinding55.dsc2Lyt : null;
                            if (linearLayout54 != null) {
                                linearLayout54.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused17) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding56 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout55 = dialogApplySubjectRegistrationBinding56 != null ? dialogApplySubjectRegistrationBinding56.dsc2Lyt : null;
                        if (linearLayout55 != null) {
                            linearLayout55.setVisibility(8);
                        }
                    }
                    try {
                        if (data.getDsc_3().size() == 0) {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding57 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout56 = dialogApplySubjectRegistrationBinding57 != null ? dialogApplySubjectRegistrationBinding57.dsc3Lyt : null;
                            if (linearLayout56 != null) {
                                linearLayout56.setVisibility(8);
                            }
                        } else {
                            DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding58 = applySubjectRegistrationDialog.get_binding();
                            LinearLayout linearLayout57 = dialogApplySubjectRegistrationBinding58 != null ? dialogApplySubjectRegistrationBinding58.dsc3Lyt : null;
                            if (linearLayout57 != null) {
                                linearLayout57.setVisibility(0);
                            }
                        }
                    } catch (NullPointerException unused18) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding59 = applySubjectRegistrationDialog.get_binding();
                        LinearLayout linearLayout58 = dialogApplySubjectRegistrationBinding59 != null ? dialogApplySubjectRegistrationBinding59.dsc3Lyt : null;
                        if (linearLayout58 != null) {
                            linearLayout58.setVisibility(8);
                        }
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerMinor1Adapter().addItems(data.getMinor_1());
                    } catch (NullPointerException unused19) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerMinor2Adapter().addItems(data.getMinor_2());
                    } catch (NullPointerException unused20) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerMinor3Adapter().addItems(data.getMinor_3());
                    } catch (NullPointerException unused21) {
                    }
                    applySubjectRegistrationDialog.getSpinnerHonourAdapter().addItems(data.getHonour());
                    try {
                        applySubjectRegistrationDialog.getSpinnerElective1Adapter().addItems(data.getElective_1());
                    } catch (NullPointerException unused22) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerElective2Adapter().addItems(data.getElective_2());
                    } catch (NullPointerException unused23) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerElective3Adapter().addItems(data.getElective_3());
                    } catch (NullPointerException unused24) {
                    }
                    applySubjectRegistrationDialog.getSpinnerGlobalElectiveAdapter().addItems(data.getGlobalelective());
                    try {
                        applySubjectRegistrationDialog.getSpinnerAdditionalElective1Adapter().addItems(data.getAdditionalelective_1());
                    } catch (NullPointerException unused25) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerAdditionalElective2Adapter().addItems(data.getAdditionalelective_2());
                    } catch (NullPointerException unused26) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerAdditionalElective3Adapter().addItems(data.getAdditionalelective_3());
                    } catch (NullPointerException unused27) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerMdc1Adapter().addItems(data.getMdc_1());
                    } catch (NullPointerException unused28) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerMdc2Adapter().addItems(data.getMdc_2());
                    } catch (NullPointerException unused29) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerMdc3Adapter().addItems(data.getMdc_3());
                    } catch (NullPointerException unused30) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerAec1Adapter().addItems(data.getAec_1());
                    } catch (NullPointerException unused31) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerAec2Adapter().addItems(data.getAec_2());
                    } catch (NullPointerException unused32) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerAec3Adapter().addItems(data.getAec_3());
                    } catch (NullPointerException unused33) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerDsc1Adapter().addItems(data.getDsc_1());
                    } catch (NullPointerException unused34) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerDsc2Adapter().addItems(data.getDsc_2());
                    } catch (NullPointerException unused35) {
                    }
                    try {
                        applySubjectRegistrationDialog.getSpinnerDsc3Adapter().addItems(data.getDsc_3());
                    } catch (NullPointerException unused36) {
                    }
                }
            }
        }));
    }

    private final void listenRegisterResponse() {
        getApplySubjectRegistrationViewModel().getRegisterResponse().observe(getViewLifecycleOwner(), new ApplySubjectRegistrationDialog$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends SuccessResponse>, Unit>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.listenRegisterResponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$listenRegisterResponse$1$WhenMappings */
            /* JADX INFO: compiled from: ApplySubjectRegistrationDialog.kt */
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
                TextView registerBtn;
                TextView registerBtn2;
                TextView textView;
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        ApplySubjectRegistrationDialog.this.showProgress();
                        return;
                    }
                    if (i == 3) {
                        ApplySubjectRegistrationDialog.this.hideProgress();
                        return;
                    }
                    if (i != 4) {
                        return;
                    }
                    ApplySubjectRegistrationDialog.this.hideProgress();
                    DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding = ApplySubjectRegistrationDialog.this.get_binding();
                    if (dialogApplySubjectRegistrationBinding == null || (textView = dialogApplySubjectRegistrationBinding.registerBtn) == null) {
                        return;
                    }
                    String message = resource.getMessage();
                    Intrinsics.checkNotNull(message);
                    ToastExtKt.showErrorToast(textView, message);
                    return;
                }
                ApplySubjectRegistrationDialog.this.hideProgress();
                SuccessResponse data = resource.getData();
                if (data != null) {
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                    if (!data.getLogin() || !data.getSuccess()) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding2 = applySubjectRegistrationDialog.get_binding();
                        if (dialogApplySubjectRegistrationBinding2 == null || (registerBtn = dialogApplySubjectRegistrationBinding2.registerBtn) == null) {
                            return;
                        }
                        Intrinsics.checkNotNullExpressionValue(registerBtn, "registerBtn");
                        ToastExtKt.showErrorToast(registerBtn, data.getError());
                        return;
                    }
                    DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding3 = applySubjectRegistrationDialog.get_binding();
                    if (dialogApplySubjectRegistrationBinding3 != null && (registerBtn2 = dialogApplySubjectRegistrationBinding3.registerBtn) != null) {
                        Intrinsics.checkNotNullExpressionValue(registerBtn2, "registerBtn");
                        ToastExtKt.showSuccessToast(registerBtn2, data.getMessage());
                    }
                    applySubjectRegistrationDialog.dismiss();
                }
            }
        }));
    }

    private final void listenUpdateResponse() {
        getApplySubjectRegistrationViewModel().getUpdateResponse().observe(getViewLifecycleOwner(), new ApplySubjectRegistrationDialog$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends SuccessResponse>, Unit>() { // from class: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.listenUpdateResponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog$listenUpdateResponse$1$WhenMappings */
            /* JADX INFO: compiled from: ApplySubjectRegistrationDialog.kt */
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
                TextView registerBtn;
                TextView registerBtn2;
                TextView textView;
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        ApplySubjectRegistrationDialog.this.showProgress();
                        return;
                    }
                    if (i == 3) {
                        ApplySubjectRegistrationDialog.this.hideProgress();
                        return;
                    }
                    if (i != 4) {
                        return;
                    }
                    ApplySubjectRegistrationDialog.this.hideProgress();
                    DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding = ApplySubjectRegistrationDialog.this.get_binding();
                    if (dialogApplySubjectRegistrationBinding == null || (textView = dialogApplySubjectRegistrationBinding.registerBtn) == null) {
                        return;
                    }
                    String message = resource.getMessage();
                    Intrinsics.checkNotNull(message);
                    ToastExtKt.showErrorToast(textView, message);
                    return;
                }
                ApplySubjectRegistrationDialog.this.hideProgress();
                SuccessResponse data = resource.getData();
                if (data != null) {
                    ApplySubjectRegistrationDialog applySubjectRegistrationDialog = ApplySubjectRegistrationDialog.this;
                    if (!data.getLogin() || !data.getSuccess()) {
                        DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding2 = applySubjectRegistrationDialog.get_binding();
                        if (dialogApplySubjectRegistrationBinding2 == null || (registerBtn = dialogApplySubjectRegistrationBinding2.registerBtn) == null) {
                            return;
                        }
                        Intrinsics.checkNotNullExpressionValue(registerBtn, "registerBtn");
                        ToastExtKt.showErrorToast(registerBtn, data.getError());
                        return;
                    }
                    DialogApplySubjectRegistrationBinding dialogApplySubjectRegistrationBinding3 = applySubjectRegistrationDialog.get_binding();
                    if (dialogApplySubjectRegistrationBinding3 != null && (registerBtn2 = dialogApplySubjectRegistrationBinding3.registerBtn) != null) {
                        Intrinsics.checkNotNullExpressionValue(registerBtn2, "registerBtn");
                        ToastExtKt.showSuccessToast(registerBtn2, data.getMessage());
                    }
                    applySubjectRegistrationDialog.dismiss();
                }
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof MainCallBackListener) {
            this.listner2 = (MainCallBackListener) context;
        } else {
            super.onAttach(context);
        }
    }

    public final void setCallBack(SubjectRegistrationFragment context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.listener = context;
    }

    public final void setCallBack2(ViewSubjectRegistrationDialog context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.listener = context;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        RegisterListener registerListener = this.listener;
        if (registerListener != null) {
            registerListener.dismiss();
        }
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
}