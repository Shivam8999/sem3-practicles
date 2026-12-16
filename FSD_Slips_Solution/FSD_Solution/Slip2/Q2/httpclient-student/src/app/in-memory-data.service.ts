import { InMemoryDbService } from 'angular-in-memory-web-api';
export class InMemoryDataService implements InMemoryDbService {
createDb() {
const students = [
{ id: 11, grade:'A', name: 'Kale swapnil' },
{ id: 12,grade:'A', name: 'Gaikwad sanjay' },
{ id: 13, grade:'B',name: 'Sham Sundar' },
{ id: 14, grade:'A',name: 'Pawar Kartik' },
{ id: 15, grade:'B',name: 'Kadam ram' },
{ id: 16,grade:'A', name: 'Ravi Sharma' }
];
return { students };
}
}
