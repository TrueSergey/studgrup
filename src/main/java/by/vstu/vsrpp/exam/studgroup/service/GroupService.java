package by.vstu.vsrpp.exam.studgroup.service;

import java.util.List;

import by.vstu.vsrpp.exam.studgroup.entity.Group;
import by.vstu.vsrpp.exam.studgroup.repository.GroupRepository;
import by.vstu.vsrpp.exam.studgroup.repository.StudentRepository;

public class GroupService {
@Autowired
private GroupRepository groupRepository;

@Autowired
	StudentRepository studentRepository;

public Map<String, Object> deleteGroupAndTransferStudents(List groupId, Long targetGroupId){
	//Получаем группу, которую надо удалить
	Group groupToDelete=groupRepository.findById(groupId)
			.orElseThrow(()->new RuntimeException("группа с Id"+groupId +"не найдена"));
	//Получаем группу,куда будут переведены студенты
	Group groupToDelete=groupRepository.findById(targetGroupId)
			.orElseThrow(()->new RuntimeException("группа для перевода студента с Id"+targetGroupId +"не найдена"));
	//Список студентов из удаленной группы
	List<Student> studentToTransfer=studentRepository.findByGroup(GroupToDelelte);
	
}
	List<Group> findAll();
}
