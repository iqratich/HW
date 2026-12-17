package ru.hw.names;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Bundle;
import android.view.MenuItem;

import java.util.Arrays;
import java.util.List;

public class MainActivity extends Activity {
    private final List<NameModel> names = Arrays.asList(
            new NameModel("Александр", "11.06, 23.06, 12.09, 20.11, 13.12",
                    "Греческое имя соединяет слова «защищать» и «мужчина». Его переводят как «защитник людей»."),
            new NameModel("Алексей", "30.03, 02.06, 18.10",
                    "От греческого глагола «защищать», «помогать». Буквальное значение имени — «защитник»."),
            new NameModel("Анастасия", "04.01, 23.03, 05.07, 11.11",
                    "Женская форма греческого имени Анастасий. Слово «анастасис» означает «воскресение»."),
            new NameModel("Андрей", "17.07, 01.09, 13.12",
                    "Восходит к греческому слову «андрейос» — «мужественный», «храбрый»."),
            new NameModel("Анна", "16.02, 07.08, 22.09, 22.12",
                    "Происходит от древнееврейского имени Ханна. Его значение — «милость», «благодать»."),
            new NameModel("Антоний", "30.01, 22.08",
                    "Древнеримское родовое имя Антониус. Его первоначальное значение точно не установлено."),
            new NameModel("Василий", "14.01, 15.01, 25.01, 12.03, 04.04",
                    "Греческое слово «басилей» означает «царь». От него образовано имя со значением «царственный»."),
            new NameModel("Виктор", "24.11",
                    "В Древнем Риме словом «виктор» называли победителя. Имя сохранило это значение."),
            new NameModel("Георгий", "21.01, 06.05, 16.11",
                    "От греческого «георгос» — «земледелец». В основе имени слова «земля» и «труд»."),
            new NameModel("Григорий", "14.01, 18.01, 21.01, 23.01, 07.02",
                    "Греческое имя со значением «бодрствующий». Его также переводят как «бдительный»."),
            new NameModel("Даниил", "17.03, 20.09, 25.09, 24.12, 30.12",
                    "Древнееврейское имя, которое переводится как «Бог — мой судья»."),
            new NameModel("Дмитрий", "09.02, 01.04, 08.11",
                    "От греческого имени Деметриос — «посвящённый Деметре», богине земледелия."),
            new NameModel("Евгений", "03.02, 20.03, 26.12",
                    "В переводе с греческого означает «благородный», буквально «хорошего рода»."),
            new NameModel("Екатерина", "07.12",
                    "Греческое имя традиционно связывают со словом «чистая». Точное происхождение спорно."),
            new NameModel("Елена", "03.06",
                    "Греческое имя, которое традиционно связывают со светом и переводят как «сияющая»."),
            new NameModel("Иван", "02.01, 28.01, 02.02, 17.02, 05.03",
                    "Русская форма имени Иоанн. Его древнееврейский источник означает «Бог милостив»."),
            new NameModel("Ирина", "18.05, 10.08",
                    "Происходит от греческого слова «эйрене», означающего «мир», «покой»."),
            new NameModel("Константин", "03.06, 15.06, 14.07, 11.08, 22.08",
                    "От латинского «констанс» — «стойкий», «постоянный». Имя носили римские императоры."),
            new NameModel("Лев", "02.03, 04.03",
                    "Имя совпадает с названием льва. В греческом языке ему соответствует Леон, в латинском — Лео."),
            new NameModel("Максим", "03.02, 26.08",
                    "Латинское «максимус» — превосходная степень слова «большой». Имя означает «величайший»."),
            new NameModel("Мария", "14.04, 05.06, 17.06, 04.08",
                    "Восходит к древнееврейскому имени Мирьям. Среди толкований встречается «любимая», но единого мнения нет."),
            new NameModel("Михаил", "23.03, 21.11",
                    "Древнееврейское имя в форме вопроса «Кто подобен Богу?»."),
            new NameModel("Николай", "22.05, 19.12",
                    "Греческое имя образовано от слов «нике» и «лаос» — «победа» и «народ». Переводится как «победа народа»."),
            new NameModel("Павел", "28.01, 12.07",
                    "Происходит от латинского «паулус» — «маленький», «малый». Изначально это было римское прозвище."),
            new NameModel("Пётр", "03.01, 12.07",
                    "Греческое слово «петрос» означает «камень». Имя также связывают с образом скалы."),
            new NameModel("София", "19.05, 17.06, 30.09",
                    "В переводе с греческого означает «мудрость». Тот же корень встречается в слове «философия»."),
            new NameModel("Фёдор", "09.01, 21.02, 01.03, 03.05, 04.05",
                    "Русская форма греческого имени Феодор. Оно складывается из слов «Бог» и «дар» и означает «Божий дар»."),
            new NameModel("Филипп", "22.01, 24.10, 27.11",
                    "Греческое имя со значением «любящий лошадей». Оно образовано от слов «любить» и «конь»."));

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(OVERRIDE_TRANSITION_OPEN, R.anim.open, android.R.anim.fade_out);
            overrideActivityTransition(OVERRIDE_TRANSITION_CLOSE, android.R.anim.fade_in, R.anim.close);
        } else {
            overridePendingTransition(R.anim.open, android.R.anim.fade_out);
        }
        setContentView(R.layout.activity_main);
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(
                    android.window.OnBackInvokedDispatcher.PRIORITY_DEFAULT, this::navigateBack);
        }
        FragmentManager manager = getFragmentManager();
        manager.addOnBackStackChangedListener(this::updateTitle);
        if (state == null) {
            manager.beginTransaction().add(R.id.content, new NamesFragment()).commit();
        }
        updateTitle();
    }

    private void navigateBack() {
        if (!getFragmentManager().popBackStackImmediate()) {
            finish();
        }
    }

    @Override
    public void onBackPressed() {
        navigateBack();
    }

    @Override
    public void finish() {
        super.finish();
        if (android.os.Build.VERSION.SDK_INT < 34) {
            overridePendingTransition(android.R.anim.fade_in, R.anim.close);
        }
    }

    List<NameModel> getNames() {
        return names;
    }

    public NameModel findByName(String name) {
        for (NameModel model : names) {
            if (model.name.equals(name)) {
                return model;
            }
        }
        return null;
    }

    private void updateTitle() {
        boolean details = getFragmentManager().getBackStackEntryCount() > 0;
        setTitle(details ? R.string.details : R.string.app_name);
        getActionBar().setDisplayHomeAsUpEnabled(details);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            getFragmentManager().popBackStack();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
