package infnet.projeto.dssb.tps.controllers;

import infnet.projeto.dssb.tps.models.Calculator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class MathController {
    @GetMapping("/adicao")
    public Double adicao(@RequestParam Double primeiraParcela, @RequestParam Double segundaParcela) {
        return Calculator.adicao(primeiraParcela, segundaParcela);
    }

    @GetMapping("/subtracao")
    public Double subtracao(@RequestParam Double minuendo, @RequestParam Double subtraendo) {
        return Calculator.subtracao(minuendo, subtraendo);
    }

    @GetMapping("/multiplicacao")
    public Double multiplicacao(@RequestParam Double multiplicando, @RequestParam Double multiplicador) {
        return Calculator.multiplicacao(multiplicando, multiplicador);
    }

    @GetMapping("/divisao")
    public Double divisao(@RequestParam Double dividendo, @RequestParam Double divisor) {
        return Calculator.divisao(dividendo, divisor);
    }

    @GetMapping("/exponenciacao")
    public Double exponenciacao(@RequestParam Double base, @RequestParam Double expoente) {
        return Calculator.exponenciacao(base, expoente);
    }
}
