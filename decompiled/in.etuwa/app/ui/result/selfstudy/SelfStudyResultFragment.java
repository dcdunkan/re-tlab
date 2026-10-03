package in.etuwa.app.ui.result.selfstudy;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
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
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.Semester;
import in.etuwa.app.data.model.result.ResultSelfStudy;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.SelfStudyResultFragmentBinding;
import in.etuwa.app.helper.SemesterSpinnerAdapter;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.ui.result.session.semlistdialogsession.SemListDialogTwo;
import in.etuwa.app.utils.RecycleExtKt;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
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
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: SelfStudyResultFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SelfStudyResultFragment extends BaseFragment implements SemListDialogTwo.SemDialogCallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private SelfStudyResultFragmentBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private boolean flag;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;

    /* JADX INFO: renamed from: selfStudyResultViewModel$delegate, reason: from kotlin metadata */
    private final Lazy selfStudyResultViewModel;

    /* JADX INFO: renamed from: spinnerAdapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerAdapter;

    /* JADX INFO: compiled from: SelfStudyResultFragment.kt */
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
    public static final SelfStudyResultFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public SelfStudyResultFragment() {
        final SelfStudyResultFragment selfStudyResultFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.result.selfstudy.SelfStudyResultFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return selfStudyResultFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(selfStudyResultFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.selfStudyResultViewModel = FragmentViewModelLazyKt.createViewModelLazy(selfStudyResultFragment, Reflection.getOrCreateKotlinClass(SelfStudyResultViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.result.selfstudy.SelfStudyResultFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.result.selfstudy.SelfStudyResultFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(SelfStudyResultViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final SelfStudyResultFragment selfStudyResultFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<SelfStudyResultAdapter>() { // from class: in.etuwa.app.ui.result.selfstudy.SelfStudyResultFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.result.selfstudy.SelfStudyResultAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SelfStudyResultAdapter invoke() {
                ComponentCallbacks componentCallbacks = selfStudyResultFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SelfStudyResultAdapter.class), b2, b3);
            }
        });
        final Function0<ParametersHolder> function1 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.result.selfstudy.SelfStudyResultFragment$spinnerAdapter$2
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
        this.spinnerAdapter = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SemesterSpinnerAdapter>() { // from class: in.etuwa.app.ui.result.selfstudy.SelfStudyResultFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.helper.SemesterSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SemesterSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = selfStudyResultFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SemesterSpinnerAdapter.class), b4, function1);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode3 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b5 = 0 == true ? 1 : 0;
        final byte b6 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode3, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.result.selfstudy.SelfStudyResultFragment$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = selfStudyResultFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b5, b6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SelfStudyResultViewModel getSelfStudyResultViewModel() {
        return (SelfStudyResultViewModel) this.selfStudyResultViewModel.getValue();
    }

    private final SelfStudyResultAdapter getAdapter() {
        return (SelfStudyResultAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getBinding, reason: from getter */
    public final SelfStudyResultFragmentBinding get_binding() {
        return this._binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SemesterSpinnerAdapter getSpinnerAdapter() {
        return (SemesterSpinnerAdapter) this.spinnerAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    /* JADX INFO: compiled from: SelfStudyResultFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/result/selfstudy/SelfStudyResultFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/result/selfstudy/SelfStudyResultFragment;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SelfStudyResultFragment newInstance() {
            return new SelfStudyResultFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = SelfStudyResultFragmentBinding.inflate(inflater, container, false);
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding = get_binding();
        if (selfStudyResultFragmentBinding != null) {
            selfStudyResultFragmentBinding.setSelfStudyResultViewModel(getSelfStudyResultViewModel());
        }
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding2 = get_binding();
        if (selfStudyResultFragmentBinding2 != null) {
            selfStudyResultFragmentBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding3 = get_binding();
        if (selfStudyResultFragmentBinding3 != null) {
            return selfStudyResultFragmentBinding3.getRoot();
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
        FloatingActionButton floatingActionButton;
        hideBaseView();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle(getString(R.string.result));
        }
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding = get_binding();
        TextView textView = selfStudyResultFragmentBinding != null ? selfStudyResultFragmentBinding.semesterText : null;
        if (textView != null) {
            textView.setText(getPreference().getUserSem());
        }
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding2 = get_binding();
        MaterialCardView materialCardView = selfStudyResultFragmentBinding2 != null ? selfStudyResultFragmentBinding2.selfStudyResultLayout : null;
        if (materialCardView != null) {
            materialCardView.setVisibility(8);
        }
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding3 = get_binding();
        RecyclerView recyclerView = selfStudyResultFragmentBinding3 != null ? selfStudyResultFragmentBinding3.rvResultSelfStudy : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding4 = get_binding();
        Spinner spinner = selfStudyResultFragmentBinding4 != null ? selfStudyResultFragmentBinding4.spinnerSem : null;
        if (spinner != null) {
            spinner.setAdapter((SpinnerAdapter) getSpinnerAdapter());
        }
        getSelfStudyResultViewModel().getResult(getPreference().getUserSemId());
        listenSemResponse();
        listenResponse();
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding5 = get_binding();
        if (selfStudyResultFragmentBinding5 != null && (floatingActionButton = selfStudyResultFragmentBinding5.fabSelfStudyResultSemester) != null) {
            floatingActionButton.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.result.selfstudy.SelfStudyResultFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SelfStudyResultFragment.setUp$lambda$0(this.f$0, view);
                }
            });
        }
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding6 = get_binding();
        Spinner spinner2 = selfStudyResultFragmentBinding6 != null ? selfStudyResultFragmentBinding6.spinnerSem : null;
        if (spinner2 != null) {
            spinner2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.result.selfstudy.SelfStudyResultFragment.setUp.2
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    TextView textView2;
                    Spinner spinner3;
                    Semester semester = SelfStudyResultFragment.this.getSpinnerAdapter().getSemester(position);
                    if (SelfStudyResultFragment.this.flag) {
                        SelfStudyResultFragment.this.getSelfStudyResultViewModel().getResult(semester.getId());
                        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding7 = SelfStudyResultFragment.this.get_binding();
                        textView2 = selfStudyResultFragmentBinding7 != null ? selfStudyResultFragmentBinding7.semesterText : null;
                        if (textView2 == null) {
                            return;
                        }
                        textView2.setText(semester.getName());
                        return;
                    }
                    SelfStudyResultFragment.this.flag = true;
                    int count = SelfStudyResultFragment.this.getSpinnerAdapter().getCount();
                    for (int i = 0; i < count; i++) {
                        if (Intrinsics.areEqual(SelfStudyResultFragment.this.getPreference().getUserSemId(), SelfStudyResultFragment.this.getSpinnerAdapter().getSemester(i).getId())) {
                            SelfStudyResultFragmentBinding selfStudyResultFragmentBinding8 = SelfStudyResultFragment.this.get_binding();
                            if (selfStudyResultFragmentBinding8 != null && (spinner3 = selfStudyResultFragmentBinding8.spinnerSem) != null) {
                                spinner3.setSelection(i);
                            }
                            SelfStudyResultFragmentBinding selfStudyResultFragmentBinding9 = SelfStudyResultFragment.this.get_binding();
                            textView2 = selfStudyResultFragmentBinding9 != null ? selfStudyResultFragmentBinding9.semesterText : null;
                            if (textView2 != null) {
                                textView2.setText(SelfStudyResultFragment.this.getSpinnerAdapter().getSemester(i).getName());
                            }
                            if (position == 0) {
                                SelfStudyResultFragment.this.getSelfStudyResultViewModel().getResult(SelfStudyResultFragment.this.getPreference().getUserSemId());
                                return;
                            }
                            return;
                        }
                    }
                }
            });
        }
        getSelfStudyResultViewModel().getSemester();
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding7 = get_binding();
        if (selfStudyResultFragmentBinding7 == null || (swipeRefreshLayout = selfStudyResultFragmentBinding7.swipeLayout) == null) {
            return;
        }
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: in.etuwa.app.ui.result.selfstudy.SelfStudyResultFragment$$ExternalSyntheticLambda3
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                SelfStudyResultFragment.setUp$lambda$1(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$0(SelfStudyResultFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentManager childFragmentManager = this$0.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        SemListDialogTwo semListDialogTwoNewInstance = SemListDialogTwo.INSTANCE.newInstance();
        semListDialogTwoNewInstance.setCallBack(this$0);
        semListDialogTwoNewInstance.show(childFragmentManager, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(SelfStudyResultFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getSelfStudyResultViewModel().getSemester();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        menu.clear();
        inflater.inflate(R.menu.action_filter, menu);
        super.onCreateOptionsMenu(menu, inflater);
    }

    private final void listenSemResponse() {
        getSelfStudyResultViewModel().getSemResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.result.selfstudy.SelfStudyResultFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SelfStudyResultFragment.listenSemResponse$lambda$3(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenSemResponse$lambda$3(SelfStudyResultFragment this$0, Resource resource) {
        Spinner spinner;
        SwipeRefreshLayout swipeRefreshLayout;
        SwipeRefreshLayout swipeRefreshLayout2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        int i2 = 0;
        if (i != 1) {
            if (i == 2) {
                SelfStudyResultFragmentBinding selfStudyResultFragmentBinding = this$0.get_binding();
                if (selfStudyResultFragmentBinding != null && (swipeRefreshLayout2 = selfStudyResultFragmentBinding.swipeLayout) != null && swipeRefreshLayout2.isRefreshing()) {
                    i2 = 1;
                }
                if (i2 == 0) {
                    this$0.showProgress();
                    return;
                }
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
            SelfStudyResultFragmentBinding selfStudyResultFragmentBinding2 = this$0.get_binding();
            if (selfStudyResultFragmentBinding2 == null || (recyclerView = selfStudyResultFragmentBinding2.rvResultSelfStudy) == null) {
                return;
            }
            RecyclerView recyclerView2 = recyclerView;
            String message = resource.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            ToastExtKt.showErrorToast(recyclerView2, message);
            return;
        }
        this$0.hideProgress();
        this$0.showBaseView();
        ArrayList<Semester> arrayList = (ArrayList) resource.getData();
        if (arrayList != null) {
            this$0.getSpinnerAdapter().addItems(arrayList);
            SelfStudyResultFragmentBinding selfStudyResultFragmentBinding3 = this$0.get_binding();
            if ((selfStudyResultFragmentBinding3 == null || (swipeRefreshLayout = selfStudyResultFragmentBinding3.swipeLayout) == null || !swipeRefreshLayout.isRefreshing()) ? false : true) {
                SelfStudyResultFragmentBinding selfStudyResultFragmentBinding4 = this$0.get_binding();
                SwipeRefreshLayout swipeRefreshLayout3 = selfStudyResultFragmentBinding4 != null ? selfStudyResultFragmentBinding4.swipeLayout : null;
                if (swipeRefreshLayout3 != null) {
                    swipeRefreshLayout3.setRefreshing(false);
                }
                int count = this$0.getSpinnerAdapter().getCount();
                while (i2 < count) {
                    if (Intrinsics.areEqual(this$0.getPreference().getUserSemId(), this$0.getSpinnerAdapter().getSemester(i2).getId())) {
                        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding5 = this$0.get_binding();
                        if (selfStudyResultFragmentBinding5 != null && (spinner = selfStudyResultFragmentBinding5.spinnerSem) != null) {
                            spinner.setSelection(i2);
                        }
                        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding6 = this$0.get_binding();
                        TextView textView = selfStudyResultFragmentBinding6 != null ? selfStudyResultFragmentBinding6.semesterText : null;
                        if (textView == null) {
                            return;
                        }
                        textView.setText(this$0.getSpinnerAdapter().getSemester(i2).getName());
                        return;
                    }
                    i2++;
                }
            }
        }
    }

    private final void listenResponse() {
        getSelfStudyResultViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.result.selfstudy.SelfStudyResultFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SelfStudyResultFragment.listenResponse$lambda$5(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$5(SelfStudyResultFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            ArrayList<ResultSelfStudy> arrayList = (ArrayList) resource.getData();
            if (arrayList != null) {
                this$0.showBaseView();
                this$0.getAdapter().addItems(arrayList);
                return;
            }
            return;
        }
        if (i == 2) {
            this$0.hideBaseView();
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
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding = this$0.get_binding();
        if (selfStudyResultFragmentBinding == null || (recyclerView = selfStudyResultFragmentBinding.rvResultSelfStudy) == null) {
            return;
        }
        RecyclerView recyclerView2 = recyclerView;
        String message = resource.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        ToastExtKt.showErrorToast(recyclerView2, message);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding = get_binding();
        if (selfStudyResultFragmentBinding == null || (recyclerView = selfStudyResultFragmentBinding.rvResultSelfStudy) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding = get_binding();
        if (selfStudyResultFragmentBinding == null || (recyclerView = selfStudyResultFragmentBinding.rvResultSelfStudy) == null) {
            return;
        }
        RecycleExtKt.hide(recyclerView);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    public final void onSemesterSelected(String id, String semName) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(semName, "semName");
        getSelfStudyResultViewModel().getResult(id);
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding = get_binding();
        TextView textView = selfStudyResultFragmentBinding != null ? selfStudyResultFragmentBinding.semesterText : null;
        if (textView == null) {
            return;
        }
        textView.setText(semName);
    }

    @Override // in.etuwa.app.ui.result.session.semlistdialogsession.SemListDialogTwo.SemDialogCallBack
    public void loadSelectedSem(String id, String sem) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sem, "sem");
        getSelfStudyResultViewModel().getResult(id);
        SelfStudyResultFragmentBinding selfStudyResultFragmentBinding = get_binding();
        TextView textView = selfStudyResultFragmentBinding != null ? selfStudyResultFragmentBinding.semesterText : null;
        if (textView == null) {
            return;
        }
        textView.setText(sem);
    }
}