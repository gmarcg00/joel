# -*- coding: utf-8 -*-

from odoo import models, fields, api


class tarea(models.Model):
    _name = 'desarrollo_software.tarea'
    _description = 'desarrollo_software.tarea'

    titulo = fields.Char()
    prioridad = fields.Selection(selection=[('baja','Baja'),('media','Media'),('alta','Alta'),('critica','Critica')])
    estado = fields.Selection(selection=[('pendiente','Pendiente'),('en Desarrollo','En Desarrollo'),('en Revisión','En Revisión'),('completada','Completada')])
    esfuerzo_estimado_horas = fields.Float()
    coste_total_calculado = fields.Text()

    proyecto_id = fields.Many2one(
        'desarrollo_software.proyecto'
    )

    desarrollador_ids = fields.Many2many(
        'desarrollo_software.desarrollador',
        string = 'Desarrolladores'
    )

    registros_tiempo_ids = fields.One2many(
        'desarrollo_software.registro_tiempo',
        'tarea_id'
    )

#    @api.depends('value')
#    def _value_pc(self):
#        for record in self:
#            record.value2 = float(record.value) / 100
