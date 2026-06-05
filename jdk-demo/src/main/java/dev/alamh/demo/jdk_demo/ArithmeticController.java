package dev.alamh.demo.jdk_demo;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/arithmetic")
public class ArithmeticController {

    @PostMapping("/add")
    public ArithmeticResponse add(@Valid @RequestBody ArithmeticRequest request) {
        return new ArithmeticResponse("add", request.getA(), request.getB(), request.getA() + request.getB());
    }

    @PostMapping("/subtract")
    public ArithmeticResponse subtract(@Valid @RequestBody ArithmeticRequest request) {
        return new ArithmeticResponse("subtract", request.getA(), request.getB(), request.getA() - request.getB());
    }

    @PostMapping("/multiply")
    public ArithmeticResponse multiply(@Valid @RequestBody ArithmeticRequest request) {
        return new ArithmeticResponse("multiply", request.getA(), request.getB(), request.getA() * request.getB());
    }

    @PostMapping("/divide")
    public ArithmeticResponse divide(@Valid @RequestBody ArithmeticRequest request) {
        if (request.getB() == 0.0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Division by zero is not allowed.");
        }
        return new ArithmeticResponse("divide", request.getA(), request.getB(), request.getA() / request.getB());
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    static class InvalidArithmeticRequest extends ResponseStatusException {
        public InvalidArithmeticRequest(String reason) {
            super(HttpStatus.BAD_REQUEST, reason);
        }
    }
}
