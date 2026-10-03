package in.etuwa.app.ui.examregistration.examsubjects;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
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
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.examregister.ExamCourseResponse;
import in.etuwa.app.data.model.examregister.ExamRegister;
import in.etuwa.app.data.model.examregister.ExamRegisterResponse;
import in.etuwa.app.data.model.examregister.RevaluationStatusResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.FragmentExamSubjectBinding;
import in.etuwa.app.helper.MainCallBackListener;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.ui.examregistration.examsubjects.detaildialog.ExamSubjectDetailDialog;
import in.etuwa.app.utils.RecycleExtKt;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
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
import kotlin.text.StringsKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: ExamSubjectFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ExamSubjectFragment extends BaseFragment implements ExamSubjectAdapter.CallBack, ExamSubjectDetailDialog.ExamDetailListner, ExamSubjectAdapter2.CallBack, ExamSubjectAdapter3.CallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentExamSubjectBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;

    /* JADX INFO: renamed from: adapter2$delegate, reason: from kotlin metadata */
    private final Lazy adapter2;

    /* JADX INFO: renamed from: adapter3$delegate, reason: from kotlin metadata */
    private final Lazy adapter3;

    /* JADX INFO: renamed from: examSubjectViewModel$delegate, reason: from kotlin metadata */
    private final Lazy examSubjectViewModel;
    private String flag;
    private String id;
    private MainCallBackListener listener;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private boolean regFlag;

    /* JADX INFO: compiled from: ExamSubjectFragment.kt */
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
    public static final ExamSubjectFragment newInstance(String str) {
        return INSTANCE.newInstance(str);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    @Override // in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectAdapter.CallBack
    public void viewBtnClicked(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
    }

    public ExamSubjectFragment() {
        final ExamSubjectFragment examSubjectFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return examSubjectFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(examSubjectFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.examSubjectViewModel = FragmentViewModelLazyKt.createViewModelLazy(examSubjectFragment, Reflection.getOrCreateKotlinClass(ExamSubjectViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(ExamSubjectViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final ExamSubjectFragment examSubjectFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ExamSubjectAdapter>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ExamSubjectAdapter invoke() {
                ComponentCallbacks componentCallbacks = examSubjectFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ExamSubjectAdapter.class), b2, b3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.adapter2 = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<ExamSubjectAdapter2>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectAdapter2, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ExamSubjectAdapter2 invoke() {
                ComponentCallbacks componentCallbacks = examSubjectFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ExamSubjectAdapter2.class), b4, b5);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode3 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b6 = 0 == true ? 1 : 0;
        final byte b7 = 0 == true ? 1 : 0;
        this.adapter3 = LazyKt.lazy(lazyThreadSafetyMode3, (Function0) new Function0<ExamSubjectAdapter3>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectFragment$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectAdapter3, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ExamSubjectAdapter3 invoke() {
                ComponentCallbacks componentCallbacks = examSubjectFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ExamSubjectAdapter3.class), b6, b7);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode4 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b8 = 0 == true ? 1 : 0;
        final byte b9 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode4, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectFragment$special$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = examSubjectFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b8, b9);
            }
        });
    }

    private final ExamSubjectViewModel getExamSubjectViewModel() {
        return (ExamSubjectViewModel) this.examSubjectViewModel.getValue();
    }

    private final ExamSubjectAdapter getAdapter() {
        return (ExamSubjectAdapter) this.adapter.getValue();
    }

    private final ExamSubjectAdapter2 getAdapter2() {
        return (ExamSubjectAdapter2) this.adapter2.getValue();
    }

    private final ExamSubjectAdapter3 getAdapter3() {
        return (ExamSubjectAdapter3) this.adapter3.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final FragmentExamSubjectBinding get_binding() {
        return this._binding;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    /* JADX INFO: compiled from: ExamSubjectFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lin/etuwa/app/ui/examregistration/examsubjects/ExamSubjectFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/examregistration/examsubjects/ExamSubjectFragment;", "flag", "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ExamSubjectFragment newInstance(String flag) {
            Intrinsics.checkNotNullParameter(flag, "flag");
            ExamSubjectFragment examSubjectFragment = new ExamSubjectFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", flag);
            examSubjectFragment.setArguments(bundle);
            return examSubjectFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.flag = arguments.getString("id");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentExamSubjectBinding.inflate(inflater, container, false);
        FragmentExamSubjectBinding fragmentExamSubjectBinding = get_binding();
        if (fragmentExamSubjectBinding != null) {
            fragmentExamSubjectBinding.setExamSubjectViewModel(getExamSubjectViewModel());
        }
        FragmentExamSubjectBinding fragmentExamSubjectBinding2 = get_binding();
        if (fragmentExamSubjectBinding2 != null) {
            fragmentExamSubjectBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentExamSubjectBinding fragmentExamSubjectBinding3 = get_binding();
        if (fragmentExamSubjectBinding3 != null) {
            return fragmentExamSubjectBinding3.getRoot();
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
        SwipeRefreshLayout swipeRefreshLayout;
        TextView textView;
        TextView textView2;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle("University Exams");
        }
        hideBaseView();
        FragmentExamSubjectBinding fragmentExamSubjectBinding = get_binding();
        RecyclerView recyclerView = fragmentExamSubjectBinding != null ? fragmentExamSubjectBinding.rvExamSubject : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        getAdapter().setCallBack(this);
        listenResponse();
        getExamSubjectViewModel().getExamData();
        FragmentExamSubjectBinding fragmentExamSubjectBinding2 = get_binding();
        LinearLayout linearLayout = fragmentExamSubjectBinding2 != null ? fragmentExamSubjectBinding2.regLyt : null;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        FragmentExamSubjectBinding fragmentExamSubjectBinding3 = get_binding();
        if (fragmentExamSubjectBinding3 != null && (textView2 = fragmentExamSubjectBinding3.registeredBtn) != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExamSubjectFragment.setUp$lambda$1(this.f$0, view);
                }
            });
        }
        FragmentExamSubjectBinding fragmentExamSubjectBinding4 = get_binding();
        if (fragmentExamSubjectBinding4 != null && (textView = fragmentExamSubjectBinding4.notRegisteredBtn) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExamSubjectFragment.setUp$lambda$2(this.f$0, view);
                }
            });
        }
        FragmentExamSubjectBinding fragmentExamSubjectBinding5 = get_binding();
        if (fragmentExamSubjectBinding5 == null || (swipeRefreshLayout = fragmentExamSubjectBinding5.swipeLayout) == null) {
            return;
        }
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectFragment$$ExternalSyntheticLambda2
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                ExamSubjectFragment.setUp$lambda$3(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(ExamSubjectFragment this$0, View view) {
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.regFlag = true;
        this$0.getExamSubjectViewModel().getExamData();
        FragmentExamSubjectBinding fragmentExamSubjectBinding = this$0.get_binding();
        if (fragmentExamSubjectBinding != null && (textView2 = fragmentExamSubjectBinding.registeredBtn) != null) {
            textView2.setBackgroundResource(R.drawable.shape_sharp_corner_fill_green);
        }
        FragmentExamSubjectBinding fragmentExamSubjectBinding2 = this$0.get_binding();
        if (fragmentExamSubjectBinding2 == null || (textView = fragmentExamSubjectBinding2.notRegisteredBtn) == null) {
            return;
        }
        textView.setBackgroundResource(R.drawable.shape_sharp_corner_fill_dark);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$2(ExamSubjectFragment this$0, View view) {
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.regFlag = false;
        this$0.getExamSubjectViewModel().getExamData();
        FragmentExamSubjectBinding fragmentExamSubjectBinding = this$0.get_binding();
        if (fragmentExamSubjectBinding != null && (textView2 = fragmentExamSubjectBinding.notRegisteredBtn) != null) {
            textView2.setBackgroundResource(R.drawable.shape_sharp_corner_fill_green);
        }
        FragmentExamSubjectBinding fragmentExamSubjectBinding2 = this$0.get_binding();
        if (fragmentExamSubjectBinding2 == null || (textView = fragmentExamSubjectBinding2.registeredBtn) == null) {
            return;
        }
        textView.setBackgroundResource(R.drawable.shape_sharp_corner_fill_dark);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$3(ExamSubjectFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getExamSubjectViewModel().getExamData();
        FragmentExamSubjectBinding fragmentExamSubjectBinding = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout = fragmentExamSubjectBinding != null ? fragmentExamSubjectBinding.swipeLayout : null;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(false);
    }

    private final void listenResponse() {
        getExamSubjectViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ExamSubjectFragment.listenResponse$lambda$5(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$5(ExamSubjectFragment this$0, Resource resource) {
        RecyclerView rvExamSubject;
        RecyclerView rvExamSubject2;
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
            FragmentExamSubjectBinding fragmentExamSubjectBinding = this$0.get_binding();
            if (fragmentExamSubjectBinding == null || (recyclerView = fragmentExamSubjectBinding.rvExamSubject) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(recyclerView, message);
            return;
        }
        this$0.hideProgress();
        ExamRegisterResponse examRegisterResponse = (ExamRegisterResponse) resource.getData();
        if (examRegisterResponse != null) {
            this$0.showBaseView();
            if (examRegisterResponse.getLogin()) {
                try {
                    if (this$0.regFlag) {
                        ExamSubjectAdapter adapter = this$0.getAdapter();
                        ArrayList<ExamRegister> regexam = examRegisterResponse.getRegexam();
                        String str = this$0.flag;
                        Intrinsics.checkNotNull(str);
                        adapter.addItems(regexam, str);
                    } else {
                        ExamSubjectAdapter adapter2 = this$0.getAdapter();
                        ArrayList<ExamRegister> notregexam = examRegisterResponse.getNotregexam();
                        String str2 = this$0.flag;
                        Intrinsics.checkNotNull(str2);
                        adapter2.addItems(notregexam, str2);
                    }
                    Unit unit = Unit.INSTANCE;
                    return;
                } catch (NullPointerException unused) {
                    FragmentExamSubjectBinding fragmentExamSubjectBinding2 = this$0.get_binding();
                    if (fragmentExamSubjectBinding2 == null || (rvExamSubject = fragmentExamSubjectBinding2.rvExamSubject) == null) {
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(rvExamSubject, "rvExamSubject");
                    ToastExtKt.showErrorToast(rvExamSubject, "No Data Found");
                    Unit unit2 = Unit.INSTANCE;
                    return;
                }
            }
            FragmentExamSubjectBinding fragmentExamSubjectBinding3 = this$0.get_binding();
            if (fragmentExamSubjectBinding3 == null || (rvExamSubject2 = fragmentExamSubjectBinding3.rvExamSubject) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(rvExamSubject2, "rvExamSubject");
            ToastExtKt.showErrorToast(rvExamSubject2, "netwok error");
        }
    }

    private final void listenStatusResponse() {
        getExamSubjectViewModel().getStatusResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ExamSubjectFragment.listenStatusResponse$lambda$7(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenStatusResponse$lambda$7(ExamSubjectFragment this$0, Resource resource) {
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
            FragmentExamSubjectBinding fragmentExamSubjectBinding = this$0.get_binding();
            if (fragmentExamSubjectBinding == null || (recyclerView = fragmentExamSubjectBinding.rvExamSubject) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(recyclerView, message);
            return;
        }
        this$0.hideProgress();
        RevaluationStatusResponse revaluationStatusResponse = (RevaluationStatusResponse) resource.getData();
        if (revaluationStatusResponse != null) {
            this$0.showBaseView();
            if (revaluationStatusResponse.getStatus()) {
                try {
                    MainCallBackListener mainCallBackListener = this$0.listener;
                    if (mainCallBackListener != null) {
                        String str = this$0.id;
                        Intrinsics.checkNotNull(str);
                        mainCallBackListener.viewRevaluationClicked(str);
                        Unit unit = Unit.INSTANCE;
                        return;
                    }
                    return;
                } catch (NullPointerException unused) {
                    Unit unit2 = Unit.INSTANCE;
                    return;
                }
            }
            MainCallBackListener mainCallBackListener2 = this$0.listener;
            if (mainCallBackListener2 != null) {
                String str2 = this$0.id;
                Intrinsics.checkNotNull(str2);
                mainCallBackListener2.revaluationClicked(str2, true);
            }
        }
    }

    private final void listenDueResponse(final String id) {
        getExamSubjectViewModel().getDueResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ExamSubjectFragment.listenDueResponse$lambda$9(this.f$0, id, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenDueResponse$lambda$9(ExamSubjectFragment this$0, String id, Resource resource) {
        RecyclerView rvExamSubject;
        RecyclerView rvExamSubject2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(id, "$id");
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
            FragmentExamSubjectBinding fragmentExamSubjectBinding = this$0.get_binding();
            if (fragmentExamSubjectBinding == null || (recyclerView = fragmentExamSubjectBinding.rvExamSubject) == null) {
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
                if (Intrinsics.areEqual(examCourseResponse.getError(), "You have a pending due. Please clear it to proceed with registering for this exam.")) {
                    FragmentExamSubjectBinding fragmentExamSubjectBinding2 = this$0.get_binding();
                    if (fragmentExamSubjectBinding2 == null || (rvExamSubject2 = fragmentExamSubjectBinding2.rvExamSubject) == null) {
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(rvExamSubject2, "rvExamSubject");
                    ToastExtKt.showErrorToast(rvExamSubject2, examCourseResponse.getError());
                    return;
                }
                MainCallBackListener mainCallBackListener = this$0.listener;
                if (mainCallBackListener != null) {
                    mainCallBackListener.showExamRegFragment(id);
                    return;
                }
                return;
            }
            FragmentExamSubjectBinding fragmentExamSubjectBinding3 = this$0.get_binding();
            if (fragmentExamSubjectBinding3 == null || (rvExamSubject = fragmentExamSubjectBinding3.rvExamSubject) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(rvExamSubject, "rvExamSubject");
            ToastExtKt.showErrorToast(rvExamSubject, "netwok error");
        }
    }

    private final void listenErrorResponse(final String id) {
        getExamSubjectViewModel().getDueResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ExamSubjectFragment.listenErrorResponse$lambda$11(this.f$0, id, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenErrorResponse$lambda$11(ExamSubjectFragment this$0, String id, Resource resource) {
        RecyclerView rvExamSubject;
        RecyclerView rvExamSubject2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(id, "$id");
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
            FragmentExamSubjectBinding fragmentExamSubjectBinding = this$0.get_binding();
            if (fragmentExamSubjectBinding == null || (recyclerView = fragmentExamSubjectBinding.rvExamSubject) == null) {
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
                if (!Intrinsics.areEqual(examCourseResponse.getError(), "")) {
                    FragmentExamSubjectBinding fragmentExamSubjectBinding2 = this$0.get_binding();
                    if (fragmentExamSubjectBinding2 == null || (rvExamSubject2 = fragmentExamSubjectBinding2.rvExamSubject) == null) {
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(rvExamSubject2, "rvExamSubject");
                    ToastExtKt.showErrorToast(rvExamSubject2, examCourseResponse.getError());
                    return;
                }
                MainCallBackListener mainCallBackListener = this$0.listener;
                if (mainCallBackListener != null) {
                    mainCallBackListener.showExamRegFragment(id);
                    return;
                }
                return;
            }
            FragmentExamSubjectBinding fragmentExamSubjectBinding3 = this$0.get_binding();
            if (fragmentExamSubjectBinding3 == null || (rvExamSubject = fragmentExamSubjectBinding3.rvExamSubject) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(rvExamSubject, "rvExamSubject");
            ToastExtKt.showErrorToast(rvExamSubject, "netwok error");
        }
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        FragmentExamSubjectBinding fragmentExamSubjectBinding = get_binding();
        if (fragmentExamSubjectBinding == null || (recyclerView = fragmentExamSubjectBinding.rvExamSubject) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        FragmentExamSubjectBinding fragmentExamSubjectBinding = get_binding();
        if (fragmentExamSubjectBinding == null || (recyclerView = fragmentExamSubjectBinding.rvExamSubject) == null) {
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
            return;
        }
        throw new RuntimeException(context + " must implement OnFragmentInteractionListener");
    }

    @Override // in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectAdapter.CallBack
    public void viewRegisterBtnClicked(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "sbce", false, 2, (Object) null)) {
            getExamSubjectViewModel().getExamDetails(id);
            listenDueResponse(id);
        } else {
            getExamSubjectViewModel().getExamDetails(id);
            listenErrorResponse(id);
        }
    }

    @Override // in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectAdapter.CallBack
    public void viewResultBtnClicked(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        MainCallBackListener mainCallBackListener = this.listener;
        if (mainCallBackListener != null) {
            mainCallBackListener.showExamResultFragment(id);
        }
    }

    @Override // in.etuwa.app.ui.examregistration.examsubjects.ExamSubjectAdapter.CallBack
    public void viewRevaatuation(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        listenStatusResponse();
        getExamSubjectViewModel().getExamStatusData(id);
    }
}