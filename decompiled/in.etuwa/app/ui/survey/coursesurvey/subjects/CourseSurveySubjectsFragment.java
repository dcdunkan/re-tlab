package in.etuwa.app.ui.survey.coursesurvey.subjects;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import in.etuwa.app.data.model.survey.courseevaluation.DoCourseSurveyResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.FragmentCourseSurveySubjectsBinding;
import in.etuwa.app.helper.MainCallBackListener;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.utils.RecycleExtKt;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: CourseSurveySubjectsFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CourseSurveySubjectsFragment extends BaseFragment implements CourseSurveySubjectsAdapter.SurveyCallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentCourseSurveySubjectsBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;

    /* JADX INFO: renamed from: courseSurveySubjectsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy courseSurveySubjectsViewModel;
    private boolean flag;
    private String id;
    private MainCallBackListener listener;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;

    /* JADX INFO: compiled from: CourseSurveySubjectsFragment.kt */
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
    public static final CourseSurveySubjectsFragment newInstance(String str) {
        return INSTANCE.newInstance(str);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public CourseSurveySubjectsFragment() {
        final CourseSurveySubjectsFragment courseSurveySubjectsFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.survey.coursesurvey.subjects.CourseSurveySubjectsFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return courseSurveySubjectsFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(courseSurveySubjectsFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.courseSurveySubjectsViewModel = FragmentViewModelLazyKt.createViewModelLazy(courseSurveySubjectsFragment, Reflection.getOrCreateKotlinClass(CourseSurveySubjectsViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.survey.coursesurvey.subjects.CourseSurveySubjectsFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.survey.coursesurvey.subjects.CourseSurveySubjectsFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(CourseSurveySubjectsViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final CourseSurveySubjectsFragment courseSurveySubjectsFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<CourseSurveySubjectsAdapter>() { // from class: in.etuwa.app.ui.survey.coursesurvey.subjects.CourseSurveySubjectsFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.survey.coursesurvey.subjects.CourseSurveySubjectsAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final CourseSurveySubjectsAdapter invoke() {
                ComponentCallbacks componentCallbacks = courseSurveySubjectsFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(CourseSurveySubjectsAdapter.class), b2, b3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.survey.coursesurvey.subjects.CourseSurveySubjectsFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = courseSurveySubjectsFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b4, b5);
            }
        });
    }

    private final CourseSurveySubjectsViewModel getCourseSurveySubjectsViewModel() {
        return (CourseSurveySubjectsViewModel) this.courseSurveySubjectsViewModel.getValue();
    }

    private final CourseSurveySubjectsAdapter getAdapter() {
        return (CourseSurveySubjectsAdapter) this.adapter.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final FragmentCourseSurveySubjectsBinding get_binding() {
        return this._binding;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    /* JADX INFO: compiled from: CourseSurveySubjectsFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lin/etuwa/app/ui/survey/coursesurvey/subjects/CourseSurveySubjectsFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/survey/coursesurvey/subjects/CourseSurveySubjectsFragment;", "id", "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CourseSurveySubjectsFragment newInstance(String id) {
            CourseSurveySubjectsFragment courseSurveySubjectsFragment = new CourseSurveySubjectsFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", id);
            courseSurveySubjectsFragment.setArguments(bundle);
            return courseSurveySubjectsFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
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
        this._binding = FragmentCourseSurveySubjectsBinding.inflate(inflater, container, false);
        FragmentCourseSurveySubjectsBinding fragmentCourseSurveySubjectsBinding = get_binding();
        if (fragmentCourseSurveySubjectsBinding != null) {
            fragmentCourseSurveySubjectsBinding.setCourseSurveySubjectsViewModel(getCourseSurveySubjectsViewModel());
        }
        FragmentCourseSurveySubjectsBinding fragmentCourseSurveySubjectsBinding2 = get_binding();
        if (fragmentCourseSurveySubjectsBinding2 != null) {
            fragmentCourseSurveySubjectsBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentCourseSurveySubjectsBinding fragmentCourseSurveySubjectsBinding3 = get_binding();
        if (fragmentCourseSurveySubjectsBinding3 != null) {
            return fragmentCourseSurveySubjectsBinding3.getRoot();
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
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle("Course Evaluation Survey");
        }
        hideBaseView();
        FragmentCourseSurveySubjectsBinding fragmentCourseSurveySubjectsBinding = get_binding();
        RecyclerView recyclerView = fragmentCourseSurveySubjectsBinding != null ? fragmentCourseSurveySubjectsBinding.rvSurvey : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        getAdapter().setSurveyCallBack(this);
        getPreference().setNewLogin(false);
        listenResponse();
        CourseSurveySubjectsViewModel courseSurveySubjectsViewModel = getCourseSurveySubjectsViewModel();
        String str = this.id;
        Intrinsics.checkNotNull(str);
        courseSurveySubjectsViewModel.getSurveySubjectsList(str);
        FragmentCourseSurveySubjectsBinding fragmentCourseSurveySubjectsBinding2 = get_binding();
        if (fragmentCourseSurveySubjectsBinding2 == null || (swipeRefreshLayout = fragmentCourseSurveySubjectsBinding2.swipeLayout) == null) {
            return;
        }
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: in.etuwa.app.ui.survey.coursesurvey.subjects.CourseSurveySubjectsFragment$$ExternalSyntheticLambda1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                CourseSurveySubjectsFragment.setUp$lambda$1(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(CourseSurveySubjectsFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CourseSurveySubjectsViewModel courseSurveySubjectsViewModel = this$0.getCourseSurveySubjectsViewModel();
        String str = this$0.id;
        Intrinsics.checkNotNull(str);
        courseSurveySubjectsViewModel.getSurveySubjectsList(str);
        FragmentCourseSurveySubjectsBinding fragmentCourseSurveySubjectsBinding = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout = fragmentCourseSurveySubjectsBinding != null ? fragmentCourseSurveySubjectsBinding.swipeLayout : null;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(false);
    }

    private final void listenResponse() {
        getCourseSurveySubjectsViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.survey.coursesurvey.subjects.CourseSurveySubjectsFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseSurveySubjectsFragment.listenResponse$lambda$3(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$3(CourseSurveySubjectsFragment this$0, Resource resource) {
        MainCallBackListener mainCallBackListener;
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
            FragmentCourseSurveySubjectsBinding fragmentCourseSurveySubjectsBinding = this$0.get_binding();
            if (fragmentCourseSurveySubjectsBinding == null || (recyclerView = fragmentCourseSurveySubjectsBinding.rvSurvey) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(recyclerView, message);
            return;
        }
        this$0.hideProgress();
        DoCourseSurveyResponse doCourseSurveyResponse = (DoCourseSurveyResponse) resource.getData();
        if (doCourseSurveyResponse != null) {
            this$0.showBaseView();
            this$0.getAdapter().addItems(doCourseSurveyResponse.getSubjects());
            int size = doCourseSurveyResponse.getSubjects().size();
            for (int i2 = 0; i2 < size; i2++) {
                if (Intrinsics.areEqual(doCourseSurveyResponse.getSubjects().get(i2).getStatus(), " Completed")) {
                    this$0.flag = true;
                } else {
                    this$0.flag = false;
                    break;
                }
            }
            if (!this$0.flag || (mainCallBackListener = this$0.listener) == null) {
                return;
            }
            mainCallBackListener.onCourseSurveyCompleted("");
        }
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        FragmentCourseSurveySubjectsBinding fragmentCourseSurveySubjectsBinding = get_binding();
        if (fragmentCourseSurveySubjectsBinding == null || (recyclerView = fragmentCourseSurveySubjectsBinding.rvSurvey) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        FragmentCourseSurveySubjectsBinding fragmentCourseSurveySubjectsBinding = get_binding();
        if (fragmentCourseSurveySubjectsBinding == null || (recyclerView = fragmentCourseSurveySubjectsBinding.rvSurvey) == null) {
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

    @Override // in.etuwa.app.ui.survey.coursesurvey.subjects.CourseSurveySubjectsAdapter.SurveyCallBack
    public void doTheSurvey(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        MainCallBackListener mainCallBackListener = this.listener;
        if (mainCallBackListener != null) {
            String str = this.id;
            Intrinsics.checkNotNull(str);
            mainCallBackListener.answerCourseSurvey(str, id);
        }
    }
}