package in.etuwa.app.ui.push;

import android.content.ComponentCallbacks;
import android.content.Intent;
import android.os.Bundle;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.etuwa.app.R;
import in.etuwa.app.data.db.MyDataBase;
import in.etuwa.app.databinding.ActivityPushBinding;
import in.etuwa.app.ui.assignment.AssignmentFragment;
import in.etuwa.app.ui.base.BaseActivity;
import in.etuwa.app.ui.circular.CircularFragment;
import in.etuwa.app.ui.counselling.CounsellingFragment;
import in.etuwa.app.ui.exam.module.ModuleTestFragment;
import in.etuwa.app.ui.exam.series.SeriesExamFragment;
import in.etuwa.app.ui.examregistration.ExamRegistrationMainFragment;
import in.etuwa.app.ui.grievance.GrievanceFragment;
import in.etuwa.app.ui.homework.HomeWorkFragment;
import in.etuwa.app.ui.internship.InternshipFragment;
import in.etuwa.app.ui.main.MainActivity;
import in.etuwa.app.ui.notice.NoticeFragment;
import in.etuwa.app.ui.result.assignment.AssignmentResultFragment;
import in.etuwa.app.ui.result.internal.InternalResultFragment;
import in.etuwa.app.ui.result.moduletest.ResultModuleTestFragment;
import in.etuwa.app.ui.result.session.SessionalFragment;
import in.etuwa.app.ui.result.tutorials.TutorialResultFragment;
import in.etuwa.app.ui.studymaterials.MaterialFragment;
import in.etuwa.app.ui.tutorial.TutorialFragment;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import me.ibrahimsn.lib.SmoothBottomBar;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: compiled from: NotificationActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class NotificationActivity extends BaseActivity implements PushAdapter.CallBack {

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private ActivityPushBinding binding;

    /* JADX INFO: renamed from: dataBase$delegate, reason: from kotlin metadata */
    private final Lazy dataBase;

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void assignments() {
    }

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void assignmentsresults() {
    }

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void counselling() {
    }

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void grievance() {
    }

    @Override // in.etuwa.app.ui.base.BaseActivity
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void homeworks() {
    }

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void internal() {
    }

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void internship() {
    }

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void material() {
    }

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void moduletest() {
    }

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void moduletestresult() {
    }

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void notice() {
    }

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void seriesexam() {
    }

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void seriesexamresults() {
    }

    @Override // in.etuwa.app.ui.base.BaseActivity
    protected void showProgress() {
    }

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void tutorial() {
    }

    @Override // in.etuwa.app.ui.push.PushAdapter.CallBack
    public void tutorialresult() {
    }

    public NotificationActivity() {
        final NotificationActivity notificationActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<PushAdapter>() { // from class: in.etuwa.app.ui.push.NotificationActivity$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.push.PushAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final PushAdapter invoke() {
                ComponentCallbacks componentCallbacks = notificationActivity;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(PushAdapter.class), qualifier, b);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.dataBase = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<MyDataBase>() { // from class: in.etuwa.app.ui.push.NotificationActivity$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.db.MyDataBase, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final MyDataBase invoke() {
                ComponentCallbacks componentCallbacks = notificationActivity;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(MyDataBase.class), b2, b3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PushAdapter getAdapter() {
        return (PushAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MyDataBase getDataBase() {
        return (MyDataBase) this.dataBase.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:120:0x033e  */
    /* JADX WARN: Code duplicated, block: B:131:0x038c  */
    /* JADX WARN: Code duplicated, block: B:142:0x03da  */
    /* JADX WARN: Code duplicated, block: B:153:0x0428  */
    /* JADX WARN: Code duplicated, block: B:164:0x0476  */
    /* JADX WARN: Code duplicated, block: B:175:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:186:0x0512  */
    /* JADX WARN: Code duplicated, block: B:18:0x0083  */
    /* JADX WARN: Code duplicated, block: B:197:0x0560  */
    /* JADX WARN: Code duplicated, block: B:208:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:43:0x0120  */
    /* JADX WARN: Code duplicated, block: B:54:0x016c  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:76:0x0206  */
    /* JADX WARN: Code duplicated, block: B:87:0x0254  */
    /* JADX WARN: Code duplicated, block: B:98:0x02a2  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        super.onCreate(savedInstanceState);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_push);
        Intrinsics.checkNotNullExpressionValue(contentView, "setContentView(this, R.layout.activity_push)");
        ActivityPushBinding activityPushBinding = (ActivityPushBinding) contentView;
        this.binding = activityPushBinding;
        if (activityPushBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPushBinding = null;
        }
        activityPushBinding.setLifecycleOwner(this);
        SmoothBottomBar smoothBottomBar = (SmoothBottomBar) findViewById(R.id.bottom_nav_new);
        smoothBottomBar.setOnItemSelected(new Function1<Integer, Unit>() { // from class: in.etuwa.app.ui.push.NotificationActivity.onCreate.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                if (i != 0) {
                    NotificationActivity.this.openMain(i);
                } else {
                    NotificationActivity.this.finish();
                }
            }
        });
        smoothBottomBar.setOnItemReselected(new Function1<Integer, Unit>() { // from class: in.etuwa.app.ui.push.NotificationActivity.onCreate.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                if (i != 0) {
                    NotificationActivity.this.openMain(i);
                } else {
                    NotificationActivity.this.finish();
                }
            }
        });
        try {
            Bundle extras = getIntent().getExtras();
            String string = extras != null ? extras.getString("title") : null;
            System.out.println((Object) ("=================" + string));
            boolean z18 = true;
            if (string != null) {
                String lowerCase = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null || !StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "assignment result published", false, 2, (Object) null)) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if (z) {
                AssignmentResultFragment assignmentResultFragment = new AssignmentResultFragment();
                if (getSupportFragmentManager().findFragmentByTag(assignmentResultFragment.getClass().getSimpleName()) instanceof AssignmentResultFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, assignmentResultFragment, "AssignmentResultFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase2 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (lowerCase2 == null || !StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "assignment", false, 2, (Object) null)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            if (z2) {
                AssignmentFragment assignmentFragment = new AssignmentFragment();
                if (getSupportFragmentManager().findFragmentByTag(assignmentFragment.getClass().getSimpleName()) instanceof AssignmentFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, assignmentFragment, "AssignmentFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase3 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                if (lowerCase3 == null || !StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) "university exam result published", false, 2, (Object) null)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            } else {
                z3 = false;
            }
            if (z3) {
                ExamRegistrationMainFragment examRegistrationMainFragment = new ExamRegistrationMainFragment();
                if (getSupportFragmentManager().findFragmentByTag(examRegistrationMainFragment.getClass().getSimpleName()) instanceof ExamRegistrationMainFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, examRegistrationMainFragment, "ExamRegistrationMainFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase4 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                if (lowerCase4 == null || !StringsKt.contains$default((CharSequence) lowerCase4, (CharSequence) "assignment", false, 2, (Object) null)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
            } else {
                z4 = false;
            }
            if (z4) {
                AssignmentFragment assignmentFragment2 = new AssignmentFragment();
                if (getSupportFragmentManager().findFragmentByTag(assignmentFragment2.getClass().getSimpleName()) instanceof AssignmentFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, assignmentFragment2, "AssignmentFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase5 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                if (lowerCase5 == null || !StringsKt.contains$default((CharSequence) lowerCase5, (CharSequence) "series exam result published", false, 2, (Object) null)) {
                    z5 = false;
                } else {
                    z5 = true;
                }
            } else {
                z5 = false;
            }
            if (z5) {
                SessionalFragment sessionalFragment = new SessionalFragment();
                if (getSupportFragmentManager().findFragmentByTag(sessionalFragment.getClass().getSimpleName()) instanceof SessionalFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, sessionalFragment, "SessionalFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase6 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                if (lowerCase6 == null || !StringsKt.contains$default((CharSequence) lowerCase6, (CharSequence) "series", false, 2, (Object) null)) {
                    z6 = false;
                } else {
                    z6 = true;
                }
            } else {
                z6 = false;
            }
            if (z6) {
                SeriesExamFragment seriesExamFragment = new SeriesExamFragment();
                if (getSupportFragmentManager().findFragmentByTag(seriesExamFragment.getClass().getSimpleName()) instanceof SeriesExamFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, seriesExamFragment, "SeriesExamFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase7 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                if (lowerCase7 == null || !StringsKt.contains$default((CharSequence) lowerCase7, (CharSequence) "home", false, 2, (Object) null)) {
                    z7 = false;
                } else {
                    z7 = true;
                }
            } else {
                z7 = false;
            }
            if (z7) {
                HomeWorkFragment homeWorkFragment = new HomeWorkFragment();
                if (getSupportFragmentManager().findFragmentByTag(homeWorkFragment.getClass().getSimpleName()) instanceof HomeWorkFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, homeWorkFragment, "HomeWorkFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase8 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase8, "toLowerCase(...)");
                if (lowerCase8 == null || !StringsKt.contains$default((CharSequence) lowerCase8, (CharSequence) "module test result published", false, 2, (Object) null)) {
                    z8 = false;
                } else {
                    z8 = true;
                }
            } else {
                z8 = false;
            }
            if (z8) {
                ResultModuleTestFragment resultModuleTestFragment = new ResultModuleTestFragment();
                if (getSupportFragmentManager().findFragmentByTag(resultModuleTestFragment.getClass().getSimpleName()) instanceof ResultModuleTestFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, resultModuleTestFragment, "ResultModuleTestFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase9 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase9, "toLowerCase(...)");
                if (lowerCase9 == null || !StringsKt.contains$default((CharSequence) lowerCase9, (CharSequence) "module", false, 2, (Object) null)) {
                    z9 = false;
                } else {
                    z9 = true;
                }
            } else {
                z9 = false;
            }
            if (z9) {
                ModuleTestFragment moduleTestFragment = new ModuleTestFragment();
                if (getSupportFragmentManager().findFragmentByTag(moduleTestFragment.getClass().getSimpleName()) instanceof ModuleTestFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, moduleTestFragment, "ModuleTestFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase10 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase10, "toLowerCase(...)");
                if (lowerCase10 == null || !StringsKt.contains$default((CharSequence) lowerCase10, (CharSequence) "material", false, 2, (Object) null)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            if (z10) {
                MaterialFragment materialFragment = new MaterialFragment();
                if (getSupportFragmentManager().findFragmentByTag(materialFragment.getClass().getSimpleName()) instanceof MaterialFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, materialFragment, "MaterialFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase11 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase11, "toLowerCase(...)");
                if (lowerCase11 == null || !StringsKt.contains$default((CharSequence) lowerCase11, (CharSequence) "counselling", false, 2, (Object) null)) {
                    z11 = false;
                } else {
                    z11 = true;
                }
            } else {
                z11 = false;
            }
            if (z11) {
                CounsellingFragment counsellingFragment = new CounsellingFragment();
                if (getSupportFragmentManager().findFragmentByTag(counsellingFragment.getClass().getSimpleName()) instanceof CounsellingFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, counsellingFragment, "CounsellingFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase12 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase12, "toLowerCase(...)");
                if (lowerCase12 == null || !StringsKt.contains$default((CharSequence) lowerCase12, (CharSequence) "internship", false, 2, (Object) null)) {
                    z12 = false;
                } else {
                    z12 = true;
                }
            } else {
                z12 = false;
            }
            if (z12) {
                InternshipFragment internshipFragment = new InternshipFragment();
                if (getSupportFragmentManager().findFragmentByTag(internshipFragment.getClass().getSimpleName()) instanceof InternshipFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, internshipFragment, "InternshipFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase13 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase13, "toLowerCase(...)");
                if (lowerCase13 == null || !StringsKt.contains$default((CharSequence) lowerCase13, (CharSequence) "notice", false, 2, (Object) null)) {
                    z13 = false;
                } else {
                    z13 = true;
                }
            } else {
                z13 = false;
            }
            if (z13) {
                NoticeFragment noticeFragment = new NoticeFragment();
                if (getSupportFragmentManager().findFragmentByTag(noticeFragment.getClass().getSimpleName()) instanceof NoticeFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, noticeFragment, "NoticeFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase14 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase14, "toLowerCase(...)");
                if (lowerCase14 == null || !StringsKt.contains$default((CharSequence) lowerCase14, (CharSequence) "tutorials result published", false, 2, (Object) null)) {
                    z14 = false;
                } else {
                    z14 = true;
                }
            } else {
                z14 = false;
            }
            if (z14) {
                TutorialResultFragment tutorialResultFragment = new TutorialResultFragment();
                if (getSupportFragmentManager().findFragmentByTag(tutorialResultFragment.getClass().getSimpleName()) instanceof TutorialResultFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, tutorialResultFragment, "TutorialResultFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase15 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase15, "toLowerCase(...)");
                if (lowerCase15 == null || !StringsKt.contains$default((CharSequence) lowerCase15, (CharSequence) "tutorials", false, 2, (Object) null)) {
                    z15 = false;
                } else {
                    z15 = true;
                }
            } else {
                z15 = false;
            }
            if (z15) {
                TutorialFragment tutorialFragment = new TutorialFragment();
                if (getSupportFragmentManager().findFragmentByTag(tutorialFragment.getClass().getSimpleName()) instanceof TutorialFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, tutorialFragment, "TutorialFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase16 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase16, "toLowerCase(...)");
                if (lowerCase16 == null || !StringsKt.contains$default((CharSequence) lowerCase16, (CharSequence) "internal", false, 2, (Object) null)) {
                    z16 = false;
                } else {
                    z16 = true;
                }
            } else {
                z16 = false;
            }
            if (z16) {
                InternalResultFragment internalResultFragment = new InternalResultFragment();
                if (getSupportFragmentManager().findFragmentByTag(internalResultFragment.getClass().getSimpleName()) instanceof InternalResultFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, internalResultFragment, "InternalResultFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase17 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase17, "toLowerCase(...)");
                if (lowerCase17 == null || !StringsKt.contains$default((CharSequence) lowerCase17, (CharSequence) "grievance", false, 2, (Object) null)) {
                    z17 = false;
                } else {
                    z17 = true;
                }
            } else {
                z17 = false;
            }
            if (z17) {
                GrievanceFragment grievanceFragment = new GrievanceFragment();
                if (getSupportFragmentManager().findFragmentByTag(grievanceFragment.getClass().getSimpleName()) instanceof GrievanceFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, grievanceFragment, "GrievanceFragment").commit();
                return;
            }
            if (string != null) {
                String lowerCase18 = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase18, "toLowerCase(...)");
                if (lowerCase18 == null || !StringsKt.contains$default((CharSequence) lowerCase18, (CharSequence) "circular", false, 2, (Object) null)) {
                    z18 = false;
                }
            } else {
                z18 = false;
            }
            if (z18) {
                CircularFragment circularFragment = new CircularFragment();
                if (getSupportFragmentManager().findFragmentByTag(circularFragment.getClass().getSimpleName()) instanceof CircularFragment) {
                    return;
                }
                getSupportFragmentManager().beginTransaction().add(R.id.push_layout, circularFragment, "CircularFragment").commit();
                return;
            }
            startActivity(new Intent(this, (Class<?>) PushActivity.class));
            PushAdapter adapter = getAdapter();
            if (adapter != null) {
                adapter.setCallBackTwo(this);
            }
            setUp();
        } catch (NullPointerException unused) {
        }
    }

    @Override // in.etuwa.app.ui.base.BaseActivity
    protected void setUp() {
        setTitle(getString(R.string.notification));
        ActivityPushBinding activityPushBinding = this.binding;
        ActivityPushBinding activityPushBinding2 = null;
        if (activityPushBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPushBinding = null;
        }
        activityPushBinding.rvPush.setAdapter(getAdapter());
        getAdapter().addItems(getDataBase().queryMessages());
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new NotificationActivity$setUp$swipeHandler$1(this));
        ActivityPushBinding activityPushBinding3 = this.binding;
        if (activityPushBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPushBinding2 = activityPushBinding3;
        }
        itemTouchHelper.attachToRecyclerView(activityPushBinding2.rvPush);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openMain(int index) {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.putExtra("bottom_index", index);
        intent.setFlags(131072);
        startActivity(intent);
        finish();
    }
}