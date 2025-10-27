package ru.kostyushin.xlsxminfinder.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import ru.kostyushin.xlsxminfinder.service.NumberService;

@Tag(
        name = "Поиск N-го минимального числа",
        description = "Контроллер для нахождения N-го минимального значения в XLSX файле с целыми числами"
)
@RestController
@RequestMapping("/api/numbers")
public class NumberController {

    private final NumberService numberService;

    public NumberController(NumberService numberService) {
        this.numberService = numberService;
    }

    @Operation(
            summary = "Получить N-тое минимальное число",
            description = """
                    Метод принимает путь к локальному XLSX-файлу и число N, 
                    после чего возвращает N-ное минимальное число из столбца с целыми числами.
                    В файле данные должны быть в одном столбце.
                    """
    )
    @GetMapping("/nth-min")
    public Integer getNthMin(
            @Parameter(
                    description = "Полный путь к локальному XLSX файлу, например: C:/Users/Alex/Downloads/numbers_large.xlsx",
                    example = "C:/Users/Admin/Downloads/numbers.xlsx"
            )
            @RequestParam(name = "filePath") String filePath,
            @Parameter(
                    description = "Номер по порядку (N). Например, 1 — минимальное, 2 — второе минимальное и т.д.",
                    example = "10",
                    schema = @Schema(type = "integer", minimum = "1")
            )
            @RequestParam(name = "n") Integer n
    ) throws Exception {
        return numberService.findNthMin(filePath, n);
    }
}