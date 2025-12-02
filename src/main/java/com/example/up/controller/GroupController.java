package com.example.up.controller;

import com.example.up.model.GroupModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.concurrent.atomic.AtomicInteger;

@Controller
public class GroupController {

    private final List<GroupModel> groups = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public GroupController() {
        groups.add(new GroupModel(idCounter.getAndIncrement(), "ПИ-101", "Иванов И.И."));
        groups.add(new GroupModel(idCounter.getAndIncrement(), "ПИ-102", "Петров П.П."));
    }

    @GetMapping("/groups")
    public String getGroups(@RequestParam(required = false) String name,
                            @RequestParam(required = false) String curator,
                            @RequestParam(required = false, defaultValue = "false") boolean includeDeleted,
                            @RequestParam(required = false, defaultValue = "0") int page,
                            Model model) {
        int size = 10;

        List<GroupModel> filtered = groups.stream()
                .filter(g -> isLike(g.getName(), name))
                .filter(g -> isLike(g.getCurator(), curator))
                .filter(g -> includeDeleted || !g.isDeleted())
                .collect(Collectors.toList());

        int total = filtered.size();
        int totalPages = (int) Math.ceil((double) total / size);
        if (page < 0) page = 0;
        else if (page >= totalPages && totalPages > 0) page = totalPages - 1;

        int fromIndex = page * size;
        int toIndex = Math.min(fromIndex + size, total);
        if (fromIndex > toIndex) {
            fromIndex = 0;
            toIndex = Math.min(size, total);
        }

        List<GroupModel> pageGroups = filtered.subList(fromIndex, toIndex);

        model.addAttribute("groups", pageGroups);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);

        model.addAttribute("nameFilter", name);
        model.addAttribute("curatorFilter", curator);
        model.addAttribute("includeDeleted", includeDeleted);

        return "groupList";
    }

    @PostMapping("/groups/add")
    public String addGroup(@RequestParam String name,
                           @RequestParam String curator) {
        GroupModel newGroup = new GroupModel(idCounter.getAndIncrement(), name, curator);
        groups.add(newGroup);
        return "redirect:/groups";
    }

    @PostMapping("/groups/delete")
    public String deleteGroup(@RequestParam int id,
                              @RequestParam(defaultValue = "physical") String type) {
        if ("logical".equalsIgnoreCase(type)) {
            groups.stream()
                    .filter(g -> g.getId() == id)
                    .findFirst()
                    .ifPresent(g -> g.setDeleted(true));
        } else {
            groups.removeIf(g -> g.getId() == id);
        }
        return "redirect:/groups";
    }

    @PostMapping("/groups/delete-many")
    public String deleteManyGroups(@RequestParam(name = "ids", required = false) List<Integer> ids,
                                   @RequestParam(defaultValue = "physical") String type) {
        if (ids == null) {
            return "redirect:/groups";
        }
        boolean logical = "logical".equalsIgnoreCase(type);
        for (Integer id : ids) {
            if (id == null) continue;
            if (logical) {
                groups.stream()
                        .filter(g -> g.getId() == id)
                        .findFirst()
                        .ifPresent(g -> g.setDeleted(true));
            } else {
                groups.removeIf(g -> g.getId() == id);
            }
        }
        return "redirect:/groups";
    }

    private boolean isLike(String field, String filter) {
        if (filter == null || filter.isBlank()) {
            return true;
        }
        return field != null && field.toLowerCase().contains(filter.toLowerCase());
    }
}


