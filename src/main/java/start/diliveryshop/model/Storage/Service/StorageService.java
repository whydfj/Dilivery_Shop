package start.diliveryshop.model.Storage.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import start.diliveryshop.model.Storage.DTO.StorageCreateDTO;
import start.diliveryshop.model.Storage.DTO.StorageResponceDTO;
import start.diliveryshop.model.Storage.DTO.StorageUpdateNameDTO;
import start.diliveryshop.model.Storage.Exception.StorageExceptionNotFound;
import start.diliveryshop.model.Storage.Mapper.StorageMapper;
import start.diliveryshop.model.Storage.Repository.StorageRepository;
import start.diliveryshop.model.Storage.Storage;

import java.util.ArrayList;
import java.util.List;

@Service
public class StorageService {


    private StorageRepository storageRepository;

    public StorageService(StorageRepository storageRepository) {
        this.storageRepository = storageRepository;
    }

    public StorageResponceDTO createStorage(StorageCreateDTO storageCreateDTO){
        Storage storage = StorageMapper.convert_StorageCreateDTO_TO_Storage(storageCreateDTO);
        return StorageMapper.convert_Storege_TO_StorageResponceDTO(storageRepository.save(storage));
    }

    public StorageResponceDTO findStorageById(int id){
        Storage storage = storageRepository.findById(id).orElseThrow(() -> new StorageExceptionNotFound("Склада под id="+id+" не существует"));
        return StorageMapper.convert_Storege_TO_StorageResponceDTO(storage);
    }

    public List<StorageResponceDTO> findallStorage(){
        List<Storage> storages= storageRepository.findAll();
        List<StorageResponceDTO> storagesResponceDTO = new ArrayList<>();

        for(Storage storage:storages){
            storagesResponceDTO.add(StorageMapper.convert_Storege_TO_StorageResponceDTO(storage));
        }
        return storagesResponceDTO;
    }

    @Transactional
    public StorageResponceDTO updateStorageName(StorageUpdateNameDTO storageUpdateNameDTO, int id){
        Storage storage = storageRepository.findById(id).orElseThrow(()-> new StorageExceptionNotFound("Склада под id="+id+" не существует"));
        storage.setName(storageUpdateNameDTO.getStorage_name());
        return StorageMapper.convert_Storege_TO_StorageResponceDTO(storageRepository.save(storage));
    }

    public void deleteStoragebyid(int id){
        Storage storage = storageRepository.findById(id).orElseThrow(() -> new StorageExceptionNotFound("Склада под id="+id+" не существует"));
        storageRepository.delete(storage);
    }
}
