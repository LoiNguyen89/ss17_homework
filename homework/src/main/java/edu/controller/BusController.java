package edu.controller;

import edu.model.entity.Bus;
import edu.model.entity.TypeSeat;
import edu.service.BusService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class BusController {

    @Autowired
    private BusService busService;


    @GetMapping("/buses")
    public String listBuses(Model model) {
        model.addAttribute("buses", busService.findAll());
        return "bus/busList";
    }


    @GetMapping("/buses/add")
    public String showAddBusForm(Model model) {
        model.addAttribute("bus", new Bus());
        model.addAttribute("types", TypeSeat.values());
        return "bus/addBus";
    }

    @PostMapping("/buses/add")
    public String addBus(@Valid @ModelAttribute("bus") Bus bus,
                         BindingResult result,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("types", TypeSeat.values());
            return "bus/addBus";
        }
        busService.save(bus);
        return "redirect:/buses";
    }

    @GetMapping("/buses/edit/{id}")
    public String showEditBusForm(@PathVariable Long id, Model model) {
        Bus bus = busService.findById(id);
        if (bus == null) {
            return "redirect:/buses";
        }
        model.addAttribute("bus", bus);
        model.addAttribute("types", TypeSeat.values());
        return "bus/editBus";
    }



    @PostMapping("/buses/edit")
    public String editBus(@Valid @ModelAttribute("bus") Bus bus,
                          BindingResult result,
                          Model model) {
        if (result.hasErrors()) {
            model.addAttribute("types", TypeSeat.values());
            return "bus/editBus";
        }
        busService.edit(bus);
        return "redirect:/buses";
    }



    @PostMapping("/buses/delete/{id}")
    public String deleteBus(@PathVariable Long id) {
        busService.deleteById(id);
        return "redirect:/buses";
    }
}
