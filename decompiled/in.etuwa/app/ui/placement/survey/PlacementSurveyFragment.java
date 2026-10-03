package in.etuwa.app.ui.placement.survey;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.chip.ChipGroup;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.placementsurvey.PlacementSurveyItem;
import in.etuwa.app.data.model.placementsurvey.PlacementSurveyListResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.FragmentPlacementSurveyBinding;
import in.etuwa.app.helper.MainCallBackListener;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.utils.RecycleExtKt;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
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
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: PlacementSurveyFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PlacementSurveyFragment extends BaseFragment implements PlacementSurveyAdapter.PlacementSurveyCallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentPlacementSurveyBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private String currentFilter;
    private boolean isSearchOpen;
    private MainCallBackListener listener;

    /* JADX INFO: renamed from: placementSurveyViewModel$delegate, reason: from kotlin metadata */
    private final Lazy placementSurveyViewModel;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;

    /* JADX INFO: compiled from: PlacementSurveyFragment.kt */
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
    public static final PlacementSurveyFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public PlacementSurveyFragment() {
        final PlacementSurveyFragment placementSurveyFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return placementSurveyFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(placementSurveyFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.placementSurveyViewModel = FragmentViewModelLazyKt.createViewModelLazy(placementSurveyFragment, Reflection.getOrCreateKotlinClass(PlacementSurveyViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(PlacementSurveyViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final PlacementSurveyFragment placementSurveyFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<PlacementSurveyAdapter>() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.placement.survey.PlacementSurveyAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final PlacementSurveyAdapter invoke() {
                ComponentCallbacks componentCallbacks = placementSurveyFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(PlacementSurveyAdapter.class), b2, b3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = placementSurveyFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b4, b5);
            }
        });
        this.currentFilter = "pending";
    }

    private final PlacementSurveyViewModel getPlacementSurveyViewModel() {
        return (PlacementSurveyViewModel) this.placementSurveyViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PlacementSurveyAdapter getAdapter() {
        return (PlacementSurveyAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getBinding, reason: from getter */
    public final FragmentPlacementSurveyBinding get_binding() {
        return this._binding;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    /* JADX INFO: compiled from: PlacementSurveyFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/placement/survey/PlacementSurveyFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/placement/survey/PlacementSurveyFragment;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final PlacementSurveyFragment newInstance() {
            return new PlacementSurveyFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentPlacementSurveyBinding.inflate(inflater, container, false);
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding = get_binding();
        if (fragmentPlacementSurveyBinding != null) {
            fragmentPlacementSurveyBinding.setPlacementSurveyViewModel(getPlacementSurveyViewModel());
        }
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding2 = get_binding();
        if (fragmentPlacementSurveyBinding2 != null) {
            fragmentPlacementSurveyBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding3 = get_binding();
        if (fragmentPlacementSurveyBinding3 != null) {
            return fragmentPlacementSurveyBinding3.getRoot();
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
        ImageView imageView;
        ChipGroup chipGroup;
        SwipeRefreshLayout swipeRefreshLayout;
        hideBaseView();
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding = get_binding();
        RecyclerView recyclerView = fragmentPlacementSurveyBinding != null ? fragmentPlacementSurveyBinding.rvPlacementSurvey : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        getAdapter().setPlacementSurveyCallBack(this);
        getPreference().setNewLogin(false);
        listenResponse();
        setupSearch();
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding2 = get_binding();
        if (fragmentPlacementSurveyBinding2 != null && (swipeRefreshLayout = fragmentPlacementSurveyBinding2.swipeLayout) != null) {
            swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyFragment$$ExternalSyntheticLambda3
                @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    PlacementSurveyFragment.setUp$lambda$0(this.f$0);
                }
            });
        }
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding3 = get_binding();
        if (fragmentPlacementSurveyBinding3 != null && (chipGroup = fragmentPlacementSurveyBinding3.chipGroupFilter) != null) {
            chipGroup.setOnCheckedStateChangeListener(new ChipGroup.OnCheckedStateChangeListener() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyFragment$$ExternalSyntheticLambda4
                @Override // com.google.android.material.chip.ChipGroup.OnCheckedStateChangeListener
                public final void onCheckedChanged(ChipGroup chipGroup2, List list) {
                    PlacementSurveyFragment.setUp$lambda$1(this.f$0, chipGroup2, list);
                }
            });
        }
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding4 = get_binding();
        if (fragmentPlacementSurveyBinding4 == null || (imageView = fragmentPlacementSurveyBinding4.ivFilter) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlacementSurveyFragment.setUp$lambda$2(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$0(PlacementSurveyFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getPlacementSurveyViewModel().getPlacementSurveyList();
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout = fragmentPlacementSurveyBinding != null ? fragmentPlacementSurveyBinding.swipeLayout : null;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(PlacementSurveyFragment this$0, ChipGroup chipGroup, List checkedIds) {
        String str;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(chipGroup, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(checkedIds, "checkedIds");
        Integer num = (Integer) CollectionsKt.firstOrNull(checkedIds);
        int i = R.id.chip_pending;
        if (num != null && num.intValue() == i) {
            str = "pending";
        } else {
            str = (num != null && num.intValue() == R.id.chip_completed) ? "completed" : "all";
        }
        this$0.currentFilter = str;
        this$0.getAdapter().setFilter(this$0.currentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$2(PlacementSurveyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getAdapter().toggleSort();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getPlacementSurveyViewModel().getPlacementSurveyList();
    }

    private final void listenResponse() {
        getPlacementSurveyViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PlacementSurveyFragment.listenResponse$lambda$4(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$4(PlacementSurveyFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            PlacementSurveyListResponse placementSurveyListResponse = (PlacementSurveyListResponse) resource.getData();
            if (placementSurveyListResponse != null) {
                this$0.showBaseView();
                ArrayList<PlacementSurveyItem> surveys = placementSurveyListResponse.getSurveys();
                if (surveys == null) {
                    surveys = new ArrayList<>();
                }
                this$0.getAdapter().addItems(surveys);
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
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding = this$0.get_binding();
        if (fragmentPlacementSurveyBinding == null || (recyclerView = fragmentPlacementSurveyBinding.rvPlacementSurvey) == null) {
            return;
        }
        RecyclerView recyclerView2 = recyclerView;
        String message = resource.getMessage();
        if (message == null) {
            message = "An error occurred";
        }
        ToastExtKt.showErrorToast(recyclerView2, message);
    }

    private final void setupSearch() {
        EditText editText;
        ImageView imageView;
        ImageView imageView2;
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding = get_binding();
        if (fragmentPlacementSurveyBinding != null && (imageView2 = fragmentPlacementSurveyBinding.ivSearch) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlacementSurveyFragment.setupSearch$lambda$5(this.f$0, view);
                }
            });
        }
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding2 = get_binding();
        if (fragmentPlacementSurveyBinding2 != null && (imageView = fragmentPlacementSurveyBinding2.ivClearSearch) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlacementSurveyFragment.setupSearch$lambda$6(this.f$0, view);
                }
            });
        }
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding3 = get_binding();
        if (fragmentPlacementSurveyBinding3 == null || (editText = fragmentPlacementSurveyBinding3.searchInput) == null) {
            return;
        }
        editText.addTextChangedListener(new TextWatcher() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyFragment.setupSearch.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String string;
                if (s == null || (string = s.toString()) == null) {
                    string = "";
                }
                FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding4 = PlacementSurveyFragment.this.get_binding();
                ImageView imageView3 = fragmentPlacementSurveyBinding4 != null ? fragmentPlacementSurveyBinding4.ivClearSearch : null;
                if (imageView3 != null) {
                    imageView3.setVisibility(string.length() > 0 ? 0 : 8);
                }
                PlacementSurveyFragment.this.getAdapter().applyCombinedFilter(string);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupSearch$lambda$5(PlacementSurveyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isSearchOpen) {
            this$0.closeSearch();
        } else {
            this$0.openSearch();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupSearch$lambda$6(PlacementSurveyFragment this$0, View view) {
        EditText editText;
        Editable text;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding = this$0.get_binding();
        if (fragmentPlacementSurveyBinding == null || (editText = fragmentPlacementSurveyBinding.searchInput) == null || (text = editText.getText()) == null) {
            return;
        }
        text.clear();
    }

    private final void openSearch() {
        EditText editText;
        ImageView imageView;
        this.isSearchOpen = true;
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding = get_binding();
        CardView cardView = fragmentPlacementSurveyBinding != null ? fragmentPlacementSurveyBinding.searchCard : null;
        if (cardView != null) {
            cardView.setVisibility(0);
        }
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding2 = get_binding();
        if (fragmentPlacementSurveyBinding2 != null && (imageView = fragmentPlacementSurveyBinding2.ivSearch) != null) {
            imageView.setImageResource(android.R.drawable.ic_menu_close_clear_cancel);
        }
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding3 = get_binding();
        ImageView imageView2 = fragmentPlacementSurveyBinding3 != null ? fragmentPlacementSurveyBinding3.ivSearch : null;
        if (imageView2 != null) {
            imageView2.setImageTintList(ColorStateList.valueOf(Color.parseColor("#545996")));
        }
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding4 = get_binding();
        if (fragmentPlacementSurveyBinding4 != null && (editText = fragmentPlacementSurveyBinding4.searchInput) != null) {
            editText.requestFocus();
        }
        Object systemService = requireContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding5 = get_binding();
        inputMethodManager.showSoftInput(fragmentPlacementSurveyBinding5 != null ? fragmentPlacementSurveyBinding5.searchInput : null, 1);
    }

    private final void closeSearch() {
        EditText editText;
        ImageView imageView;
        EditText editText2;
        Editable text;
        this.isSearchOpen = false;
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding = get_binding();
        IBinder windowToken = null;
        CardView cardView = fragmentPlacementSurveyBinding != null ? fragmentPlacementSurveyBinding.searchCard : null;
        if (cardView != null) {
            cardView.setVisibility(8);
        }
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding2 = get_binding();
        if (fragmentPlacementSurveyBinding2 != null && (editText2 = fragmentPlacementSurveyBinding2.searchInput) != null && (text = editText2.getText()) != null) {
            text.clear();
        }
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding3 = get_binding();
        if (fragmentPlacementSurveyBinding3 != null && (imageView = fragmentPlacementSurveyBinding3.ivSearch) != null) {
            imageView.setImageResource(R.drawable.ic_search);
        }
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding4 = get_binding();
        ImageView imageView2 = fragmentPlacementSurveyBinding4 != null ? fragmentPlacementSurveyBinding4.ivSearch : null;
        if (imageView2 != null) {
            imageView2.setImageTintList(ColorStateList.valueOf(Color.parseColor("#545996")));
        }
        Object systemService = requireContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding5 = get_binding();
        if (fragmentPlacementSurveyBinding5 != null && (editText = fragmentPlacementSurveyBinding5.searchInput) != null) {
            windowToken = editText.getWindowToken();
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        getAdapter().applyCombinedFilter("");
    }

    @Override // in.etuwa.app.ui.placement.survey.PlacementSurveyAdapter.PlacementSurveyCallBack
    public void doPlacementSurvey(String trainingId, String surveyId, String trainingName) {
        Intrinsics.checkNotNullParameter(trainingId, "trainingId");
        Intrinsics.checkNotNullParameter(surveyId, "surveyId");
        Intrinsics.checkNotNullParameter(trainingName, "trainingName");
        MainCallBackListener mainCallBackListener = this.listener;
        if (mainCallBackListener != null) {
            mainCallBackListener.doPlacementSurvey(trainingId, surveyId, trainingName);
        }
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding = get_binding();
        if (fragmentPlacementSurveyBinding == null || (recyclerView = fragmentPlacementSurveyBinding.rvPlacementSurvey) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        FragmentPlacementSurveyBinding fragmentPlacementSurveyBinding = get_binding();
        if (fragmentPlacementSurveyBinding == null || (recyclerView = fragmentPlacementSurveyBinding.rvPlacementSurvey) == null) {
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
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = null;
        getAdapter().setPlacementSurveyCallBack(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }
}