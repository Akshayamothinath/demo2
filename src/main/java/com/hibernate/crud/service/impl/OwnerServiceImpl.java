package com.hibernate.crud.service.impl;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.exception.DuplicateOwnerFoundException;
import com.hibernate.crud.exception.OwnerNotFoundException;
import com.hibernate.crud.repository.OwnerRepository;
import com.hibernate.crud.repository.impl.OwnerRepositoryImpl;
import com.hibernate.crud.service.OwnerService;

import java.util.List;
import java.util.Objects;

public class OwnerServiceImpl implements OwnerService {
    private OwnerRepository ownerRepository;

    public OwnerServiceImpl(){
        this.ownerRepository=new OwnerRepositoryImpl();
    }
    @Override
    public void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerFoundException {
        OwnerDTO ownerDTO1 = findOwner(ownerDTO.getId());
        if (Objects.nonNull(ownerDTO)){
            throw new DuplicateOwnerFoundException("Owner already exists");
        }
        return ownerRepository.saveOwner(MapperUtil.DTOToEntity(ownerDTO1));
    }

    @Override
    public OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException {
        return null;
    }

    @Override
    public void updatePetDetails(int owner, String petName) throws OwnerNotFoundException {

    }

    @Override
    public void deleteOwner(int ownerId) throws OwnerNotFoundException {

    }

    @Override
    public List<OwnerDTO> findAllOwners() {
        return List.of();
    }
}
