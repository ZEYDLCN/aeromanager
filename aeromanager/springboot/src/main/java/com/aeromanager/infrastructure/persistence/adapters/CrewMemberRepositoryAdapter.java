package com.aeromanager.infrastructure.persistence.adapters;

import com.aeromanager.application.ports.out.CrewMemberRepository;
import com.aeromanager.domain.entities.CrewMember;
import com.aeromanager.domain.enums.CrewRole;
import com.aeromanager.infrastructure.persistence.mappers.CrewMemberMapper;
import com.aeromanager.infrastructure.persistence.repositories.CrewMemberJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class CrewMemberRepositoryAdapter implements CrewMemberRepository {
    private final CrewMemberJpaRepository repository;
    private final CrewMemberMapper mapper;

    public CrewMemberRepositoryAdapter(CrewMemberJpaRepository repository, CrewMemberMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public CrewMember save(CrewMember crewMember) {
        return mapper.toDomain(repository.save(mapper.toEntity(crewMember)));
    }

    @Override
    public Optional<CrewMember> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<CrewMember> findAll() {
        return repository.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<CrewMember> findByRole(CrewRole role) {
        return repository.findByRole(role).stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
