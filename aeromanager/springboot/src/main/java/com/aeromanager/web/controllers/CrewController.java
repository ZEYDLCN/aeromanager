package com.aeromanager.web.controllers;

import com.aeromanager.application.ports.in.ManageCrewPort;
import com.aeromanager.domain.entities.CrewMember;
import com.aeromanager.domain.enums.CrewRole;
import com.aeromanager.web.dto.CreateCrewMemberRequest;
import com.aeromanager.web.dto.CrewMemberResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/crew")
@Tag(name = "Crew Management", description = "Endpoints for managing crew members")
@RequiredArgsConstructor
public class CrewController {

    private final ManageCrewPort manageCrewPort;

    @PostMapping
    @Operation(summary = "Create a new crew member")
    public ResponseEntity<CrewMemberResponse> createCrewMember(@Valid @RequestBody CreateCrewMemberRequest request) {
        CrewMember crewMember = manageCrewPort.createCrewMember(
                request.firstName(),
                request.lastName(),
                request.role(),
                request.qualifiedAircraftTypes()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(CrewMemberResponse.fromDomain(crewMember));
    }

    @GetMapping
    @Operation(summary = "Get all crew members or filter by role")
    public ResponseEntity<List<CrewMemberResponse>> getAllCrewMembers(@RequestParam(required = false) CrewRole role) {
        List<CrewMember> members = role != null 
                ? manageCrewPort.getCrewMembersByRole(role)
                : manageCrewPort.getAllCrewMembers();
        
        List<CrewMemberResponse> responses = members.stream()
                .map(CrewMemberResponse::fromDomain)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get crew member by ID")
    public ResponseEntity<CrewMemberResponse> getCrewMemberById(@PathVariable Long id) {
        CrewMember crewMember = manageCrewPort.getCrewMemberById(id);
        return ResponseEntity.ok(CrewMemberResponse.fromDomain(crewMember));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete crew member")
    public ResponseEntity<Void> deleteCrewMember(@PathVariable Long id) {
        manageCrewPort.deleteCrewMember(id);
        return ResponseEntity.noContent().build();
    }
}
