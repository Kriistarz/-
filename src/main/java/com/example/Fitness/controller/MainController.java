package com.example.Fitness.controller;

import com.example.Fitness.model.*;
import com.example.Fitness.repository.*;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Основной контроллер приложения Fitness .
 *
 * <p>Управляет бизнес-логикой взаимодействия с клиентами, тренерами
 * и справочником специализаций.
 */
@Controller
public class MainController {

    @Autowired private ClientRepository clientRepo;
    @Autowired private CoachRepository coachRepo;
    @Autowired private SpecializationRepository specRepo;

    /**
     * Отображает главную страницу приложения.
     *
     * @return имя шаблона index.html
     */
    @GetMapping("/")
    public String index() {
        return "index";
    }

    // --- КЛИЕНТЫ ---

    /**
     * Отображает список клиентов с поддержкой фильтрации по ФИО.
     *
     * @param keyword ключевое слово для поиска
     * @param model модель для передачи данных в представление
     * @return шаблон страницы клиентов
     */
    @GetMapping("/clients")
    public String listClients(@RequestParam(value = "keyword", required = false) String keyword,
                              Model model) {
        List<Client> list;
        if (keyword != null && !keyword.isEmpty()) {
            list = clientRepo.searchByKeyword(keyword);
        } else {
            list = clientRepo.findAll();
        }
        model.addAttribute("clients", list);
        model.addAttribute("specs", specRepo.findAll());
        model.addAttribute("newClient", new Client());
        model.addAttribute("keyword", keyword);
        return "clients";
    }

    /**
     * Сохраняет данные нового клиента.
     *
     * @param client объект клиента
     * @param result результат валидации формы
     * @param model модель данных
     * @return перенаправление на список клиентов
     */
    @PostMapping("/clients/save")
    public String saveClient(@Valid @ModelAttribute("newClient") Client client,
                             BindingResult result,
                             Model model) {
        if (result.hasErrors()) {
            model.addAttribute("clients", clientRepo.findAll());
            model.addAttribute("specs", specRepo.findAll());
            return "clients";
        }
        clientRepo.save(client);
        return "redirect:/clients";
    }

    /**
     * Удаляет клиента из базы данных.
     *
     * @param id идентификатор клиента
     * @return перенаправление на список клиентов
     */
    @GetMapping("/clients/delete/{id}")
    public String deleteClient(@PathVariable Long id) {
        clientRepo.deleteById(id);
        return "redirect:/clients";
    }

    /**
     * Отображает страницу для редактирования клиента.
     *
     * @param id идентификатор клиента
     * @param model модель данных
     * @return шаблон формы редактирования
     */
    @GetMapping("/clients/edit/{id}")
    public String editClient(@PathVariable("id") Long id, Model model) {
        Client client = clientRepo.findById(id).orElseThrow();
        model.addAttribute("client", client);
        model.addAttribute("specs", specRepo.findAll());
        return "edit-client";
    }

    // --- ТРЕНЕРЫ ---

    /**
     * Отображает полный список тренеров.
     *
     * @param model модель данных
     * @return шаблон страницы тренеров
     */
    @GetMapping("/coaches")
    public String listCoaches(Model model) {
        model.addAttribute("coaches", coachRepo.findAll());
        model.addAttribute("specs", specRepo.findAll());
        model.addAttribute("newCoach", new Coach());
        return "coaches";
    }

    /**
     * Добавляет нового тренера в систему.
     *
     * @param coach объект тренера
     * @param result результат валидации
     * @param model модель данных
     * @return перенаправление на список тренеров
     */
    @PostMapping("/coaches/save")
    public String saveCoach(@Valid @ModelAttribute("newCoach") Coach coach,
                            BindingResult result,
                            Model model) {
        if (result.hasErrors()) {
            model.addAttribute("coaches", coachRepo.findAll());
            model.addAttribute("specs", specRepo.findAll());
            return "coaches";
        }
        coachRepo.save(coach);
        return "redirect:/coaches";
    }

    /**
     * Удаляет тренера по идентификатору.
     *
     * @param id идентификатор тренера
     * @return перенаправление на список тренеров
     */
    @GetMapping("/coaches/delete/{id}")
    public String deleteCoach(@PathVariable Long id) {
        coachRepo.deleteById(id);
        return "redirect:/coaches";
    }

    /**
     * Отображает форму редактирования данных тренера.
     *
     * @param id идентификатор тренера
     * @param model модель данных
     * @return шаблон редактирования
     */
    @GetMapping("/coaches/edit/{id}")
    public String editCoach(@PathVariable Long id, Model model) {
        Coach coach = coachRepo.findById(id).orElseThrow();
        model.addAttribute("coach", coach);
        model.addAttribute("specs", specRepo.findAll());
        return "edit-coach";
    }

    // --- СПЕЦИАЛИЗАЦИИ ---

    /**
     * Отображает список специализаций.
     *
     * @param model модель данных
     * @return шаблон страницы специализаций
     */
    @GetMapping("/specs")
    public String listSpecs(Model model) {
        model.addAttribute("specs", specRepo.findAll());
        model.addAttribute("newSpec", new Specialization());
        return "specs";
    }

    /**
     * Сохраняет специализацию с проверкой на дубликаты.
     *
     * @param spec объект специализации
     * @param result результат валидации
     * @param model модель данных
     * @param ra атрибуты для передачи сообщений об ошибках
     * @return перенаправление на список специализаций
     */
    @PostMapping("/specs/save")
    public String saveSpec(@Valid @ModelAttribute("newSpec") Specialization spec,
                           BindingResult result,
                           Model model,
                           RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("specs", specRepo.findAll());
            return "specs";
        }

        boolean isDuplicate = specRepo.findAll().stream()
                .anyMatch(s -> s.getName().equalsIgnoreCase(spec.getName())
                        && !s.getSpecialization_number().equals(spec.getSpecialization_number()));

        if (isDuplicate) {
            ra.addFlashAttribute("error", "Направление '" + spec.getName() + "' уже существует!");
            return "redirect:/specs";
        }

        specRepo.save(spec);
        return "redirect:/specs";
    }

    /**
     * Безопасно удаляет специализацию.
     *
     * @param id идентификатор специализации
     * @return перенаправление на список
     */
    @GetMapping("/specs/delete/{id}")
    public String deleteSpec(@PathVariable("id") Long id) {
        try {
            specRepo.deleteById(id);
        } catch (Exception e) {
            System.out.println("Ошибка удаления: запись используется в других таблицах");
        }
        return "redirect:/specs";
    }

    /**
     * Отображает форму редактирования специализации.
     *
     * @param id идентификатор
     * @param model модель данных
     * @return шаблон редактирования специализации
     */
    @GetMapping("/specs/edit/{id}")
    public String editSpec(@PathVariable Long id, Model model) {
        Specialization spec = specRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Неверный ID: " + id));
        model.addAttribute("spec", spec);
        return "edit-spec";
    }
}