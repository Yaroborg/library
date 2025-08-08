package com.codewithmosh.library.mapper;
import com.codewithmosh.library.DTO.UserDto;
import com.codewithmosh.library.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {
    // ДТО в сущность (UserDto -> User)
    @Mapping(source = "username", target = "name")
    User toEntity(UserDto userDto);

    // Сущность в ДТО (User -> UserDto)
    @Mapping(source = "name", target = "username")
    UserDto toDto(User user);
}


