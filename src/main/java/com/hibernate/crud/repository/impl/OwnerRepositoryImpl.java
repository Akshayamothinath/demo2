package com.hibernate.crud.repository.impl;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.exception.DuplicateOwnerFoundException;
import com.hibernate.crud.exception.OwnerNotFoundException;
import com.hibernate.crud.repository.OwnerRepository;

import java.util.List;

public class OwnerRepositoryImpl implements OwnerRepository {
    @Override
    public void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerFoundException {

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
